import java.time.LocalDateTime;

public class GameStoreService {
    public static final int MAX_GAMES = 100;
    public static final int MAX_ORDERS = 500;

    private final FileStorage storage;
    private final Game[] games;
    private final Order[] orders;
    private int gameCount;
    private int orderCount;

    public GameStoreService() {
        storage = new FileStorage();
        games = storage.loadGames();
        orders = storage.loadOrders();
        gameCount = countGames();
        orderCount = countOrders();
        seedSampleGamesWhenEmpty();
    }

    public String addGame(String gameId, String title, String genre, String platform, double price, int stock) {
        if (gameCount >= MAX_GAMES) {
            return "Game catalog is full.";
        }
        if (isBlank(gameId) || isBlank(title) || isBlank(genre) || isBlank(platform)) {
            return "All game fields are required.";
        }
        if (price <= 0 || stock < 0) {
            return "Price must be positive and stock cannot be negative.";
        }
        if (findGameById(gameId) != null) {
            return "A game with this ID already exists.";
        }

        games[gameCount] = new Game(gameId.trim(), title.trim(), genre.trim(), platform.trim(), price, stock);
        gameCount++;
        saveAllData();
        return "Game added successfully.";
    }

    public String removeGame(String gameId) {
        int index = findGameIndex(gameId);
        if (index == -1) {
            return "Game ID was not found.";
        }
        if (hasActiveOrdersForGame(gameId)) {
            return "This game has active orders and cannot be removed yet.";
        }

        for (int cursor = index; cursor < gameCount - 1; cursor++) {
            games[cursor] = games[cursor + 1];
        }
        games[gameCount - 1] = null;
        gameCount--;
        saveAllData();
        return "Game removed successfully.";
    }

    public String bookGame(String gameId, String customerName, String customerEmail, int quantity) {
        Game game = findGameById(gameId);
        if (game == null) {
            return "Game ID was not found.";
        }
        if (isBlank(customerName) || !isValidEmail(customerEmail)) {
            return "Enter a customer name and a valid email address.";
        }
        if (quantity <= 0) {
            return "Quantity must be at least 1.";
        }
        if (quantity > game.getStock()) {
            return "Not enough stock is available.";
        }
        if (orderCount >= MAX_ORDERS) {
            return "Order list is full.";
        }

        String orderId = generateOrderId();
        double total = game.getPrice() * quantity;
        orders[orderCount] = new Order(orderId, game.getGameId(), game.getTitle(), customerName.trim(),
                customerEmail.trim(), quantity, total, "Active", LocalDateTime.now());
        orderCount++;
        game.setStock(game.getStock() - quantity);
        saveAllData();
        return "Order created successfully. Order ID: " + orderId;
    }

    public String cancelOrder(String orderId) {
        Order order = findOrderById(orderId);
        if (order == null) {
            return "Order ID was not found.";
        }
        if (!order.isActive()) {
            return "This order is already cancelled.";
        }

        Game game = findGameById(order.getGameId());
        if (game != null) {
            game.setStock(game.getStock() + order.getQuantity());
        }
        order.cancel();
        saveAllData();
        return "Order cancelled successfully.";
    }

    public Game[] getAllGames() {
        Game[] result = new Game[gameCount];
        for (int index = 0; index < gameCount; index++) {
            result[index] = games[index];
        }
        return result;
    }

    public Order[] getAllOrders() {
        Order[] result = new Order[orderCount];
        for (int index = 0; index < orderCount; index++) {
            result[index] = orders[index];
        }
        return result;
    }

    public Order[] listOrdersByGame(String gameId) {
        int matches = 0;
        for (int index = 0; index < orderCount; index++) {
            if (orders[index].getGameId().equalsIgnoreCase(gameId)) {
                matches++;
            }
        }

        Order[] result = new Order[matches];
        int resultIndex = 0;
        for (int index = 0; index < orderCount; index++) {
            if (orders[index].getGameId().equalsIgnoreCase(gameId)) {
                result[resultIndex] = orders[index];
                resultIndex++;
            }
        }
        return result;
    }

    public Order findOrderById(String orderId) {
        if (isBlank(orderId)) {
            return null;
        }
        for (int index = 0; index < orderCount; index++) {
            if (orders[index].getOrderId().equalsIgnoreCase(orderId.trim())) {
                return orders[index];
            }
        }
        return null;
    }

    public Game findGameById(String gameId) {
        int index = findGameIndex(gameId);
        if (index == -1) {
            return null;
        }
        return games[index];
    }

    public String buildGameListText() {
        if (gameCount == 0) {
            return "No games available.";
        }
        StringBuilder builder = new StringBuilder();
        for (int index = 0; index < gameCount; index++) {
            builder.append(games[index]).append(System.lineSeparator());
        }
        return builder.toString();
    }

    public String buildOrderListText(Order[] orderList) {
        if (orderList.length == 0) {
            return "No orders found.";
        }
        StringBuilder builder = new StringBuilder();
        for (Order order : orderList) {
            builder.append(order).append(System.lineSeparator());
        }
        return builder.toString();
    }

    public void saveAllData() {
        storage.saveGames(games, gameCount);
        storage.saveOrders(orders, orderCount);
    }

    private int findGameIndex(String gameId) {
        if (isBlank(gameId)) {
            return -1;
        }
        for (int index = 0; index < gameCount; index++) {
            if (games[index].getGameId().equalsIgnoreCase(gameId.trim())) {
                return index;
            }
        }
        return -1;
    }

    private boolean hasActiveOrdersForGame(String gameId) {
        for (int index = 0; index < orderCount; index++) {
            if (orders[index].getGameId().equalsIgnoreCase(gameId) && orders[index].isActive()) {
                return true;
            }
        }
        return false;
    }

    private String generateOrderId() {
        return "ORD" + (1001 + orderCount);
    }

    private int countGames() {
        int count = 0;
        while (count < games.length && games[count] != null) {
            count++;
        }
        return count;
    }

    private int countOrders() {
        int count = 0;
        while (count < orders.length && orders[count] != null) {
            count++;
        }
        return count;
    }

    private boolean isValidEmail(String email) {
        return !isBlank(email) && email.contains("@") && email.contains(".");
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private void seedSampleGamesWhenEmpty() {
        if (gameCount > 0) {
            return;
        }
        addGame("G101", "Stellar Quest", "Adventure", "PC", 39.99, 25);
        addGame("G102", "Turbo Drift 9", "Racing", "PlayStation", 59.99, 15);
        addGame("G103", "Castle Forge", "Strategy", "Xbox", 49.99, 20);
    }
}
