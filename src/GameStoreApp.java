import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;

public class GameStoreApp extends JFrame {
    private static final int MAX_CART_ITEMS = 50;
    private static final Color NAVY = new Color(24, 42, 70);
    private static final Color BLUE = new Color(37, 99, 235);
    private static final Color TEAL = new Color(20, 150, 130);
    private static final Color GREEN = new Color(34, 139, 87);
    private static final Color RED = new Color(190, 72, 72);
    private static final Color ORANGE = new Color(236, 134, 39);
    private static final Color BACKGROUND = new Color(244, 247, 252);
    private static final Color TEXT_DARK = new Color(12, 22, 36);
    private static final Color TEXT_MUTED_DARK = new Color(35, 48, 65);

    private final GameStoreService service = new GameStoreService();
    private final CartItem[] cartItems = new CartItem[MAX_CART_ITEMS];
    private int cartCount = 0;

    private final DefaultTableModel gameTableModel = new DefaultTableModel(
            new String[] { "Game ID", "Title", "Genre", "Platform", "Price", "Stock" }, 0);
    private final DefaultTableModel orderTableModel = new DefaultTableModel(
            new String[] { "Order ID", "Game ID", "Game", "Customer", "Qty", "Total", "Status" }, 0);
    private final DefaultTableModel cartTableModel = new DefaultTableModel(
            new String[] { "Game ID", "Title", "Qty", "Price", "Total" }, 0);

    private JTable gameTable;
    private JTable orderTable;
    private JTable cartTable;
    private JTextArea detailsArea;
    private JLabel statusLabel;
    private JLabel cartSummaryLabel;

    private JTextField gameIdField;
    private JTextField titleField;
    private JTextField genreField;
    private JTextField platformField;
    private JTextField priceField;
    private JTextField stockField;
    private JTextField removeGameIdField;
    private JTextField orderGameIdField;
    private JTextField customerNameField;
    private JTextField customerEmailField;
    private JTextField quantityField;
    private JTextField viewOrderIdField;
    private JTextField cancelOrderIdField;
    private JTextField listGameIdField;

    public GameStoreApp() {
        setTitle("PixelCart Online Game Store");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1240, 760));
        setLocationRelativeTo(null);
        buildInterface();
        refreshTables();
        refreshCartTable();
        setStatus("Ready. Select a game, add it to the cart, then checkout.");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Swing's default style is a safe fallback.
            }
            new GameStoreApp().setVisible(true);
        });
    }

    private void buildInterface() {
        JPanel root = new JPanel(new BorderLayout(14, 14));
        root.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        root.setBackground(BACKGROUND);
        root.add(buildHeader(), BorderLayout.NORTH);
        root.add(buildMainContent(), BorderLayout.CENTER);
        root.add(buildStatusBar(), BorderLayout.SOUTH);
        setContentPane(root);
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout(14, 4));
        header.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        header.setBackground(NAVY);

        JPanel titlePanel = new JPanel(new BorderLayout(4, 4));
        titlePanel.setOpaque(false);
        JLabel heading = new JLabel("PixelCart Online Game Store");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 30));
        heading.setForeground(Color.WHITE);
        JLabel subheading = new JLabel("A colorful Java store with catalog tools, order tracking, and a shopping cart.");
        subheading.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subheading.setForeground(new Color(232, 241, 252));
        titlePanel.add(heading, BorderLayout.NORTH);
        titlePanel.add(subheading, BorderLayout.SOUTH);

        JPanel cartBadge = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        cartBadge.setOpaque(false);
        cartBadge.add(new CartIconPanel());
        cartSummaryLabel = new JLabel();
        cartSummaryLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        cartSummaryLabel.setForeground(Color.WHITE);
        cartBadge.add(cartSummaryLabel);

        header.add(titlePanel, BorderLayout.CENTER);
        header.add(cartBadge, BorderLayout.EAST);
        return header;
    }

    private JSplitPane buildMainContent() {
        JTabbedPane actions = new JTabbedPane();
        actions.setPreferredSize(new Dimension(390, 620));
        actions.setFont(new Font("Segoe UI", Font.BOLD, 13));
        actions.addTab("Games", buildGamePanel());
        actions.addTab("Shop", buildOrderPanel());
        actions.addTab("Find", buildSearchPanel());
        styleTabs(actions);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, actions, buildTablesPanel());
        splitPane.setResizeWeight(0);
        splitPane.setDividerLocation(400);
        splitPane.setBorder(null);
        return splitPane;
    }

    private JPanel buildTablesPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setOpaque(false);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 13));
        gameTable = buildTable(gameTableModel);
        orderTable = buildTable(orderTableModel);
        cartTable = buildTable(cartTableModel);
        gameTable.getSelectionModel().addListSelectionListener(event -> fillSelectedGameFields());
        orderTable.getSelectionModel().addListSelectionListener(event -> fillSelectedOrderFields());

        tabs.addTab("Available Games", new JScrollPane(gameTable));
        tabs.addTab("Shopping Cart", new JScrollPane(cartTable));
        tabs.addTab("Orders", new JScrollPane(orderTable));
        styleTabs(tabs);

        detailsArea = new JTextArea();
        detailsArea.setEditable(false);
        detailsArea.setRows(7);
        detailsArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        detailsArea.setForeground(TEXT_DARK);
        detailsArea.setBackground(new Color(252, 253, 255));
        detailsArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(tabs, BorderLayout.CENTER);
        panel.add(wrapWithTitle("Receipt And Messages", new JScrollPane(detailsArea)), BorderLayout.SOUTH);
        return panel;
    }

    private JTable buildTable(DefaultTableModel model) {
        JTable table = new JTable(model) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(219, 232, 246));
        table.getTableHeader().setForeground(TEXT_DARK);
        table.setForeground(TEXT_DARK);
        table.setSelectionBackground(new Color(214, 236, 255));
        table.setSelectionForeground(TEXT_DARK);
        table.setGridColor(new Color(222, 228, 235));
        table.setShowVerticalLines(false);
        return table;
    }

    private void styleTabs(JTabbedPane tabs) {
        tabs.setForeground(TEXT_DARK);
        tabs.setBackground(new Color(226, 234, 244));
        for (int index = 0; index < tabs.getTabCount(); index++) {
            tabs.setForegroundAt(index, TEXT_DARK);
            tabs.setBackgroundAt(index, new Color(226, 234, 244));
        }
        tabs.setOpaque(true);
    }

    private JPanel buildGamePanel() {
        JPanel panel = formPanel("Catalog Actions", BLUE);
        gameIdField = addField(panel, "Game ID", 1);
        titleField = addField(panel, "Title", 2);
        genreField = addField(panel, "Genre", 3);
        platformField = addField(panel, "Platform", 4);
        priceField = addField(panel, "Price", 5);
        stockField = addField(panel, "Stock", 6);
        addButton(panel, "Add Game", 7, GREEN, this::handleAddGame);
        removeGameIdField = addField(panel, "Remove ID", 8);
        addButton(panel, "Remove Selected Game", 9, RED, this::handleRemoveGame);
        addButton(panel, "Refresh Catalog", 10, BLUE, this::refreshTables);
        return panel;
    }

    private JPanel buildOrderPanel() {
        JPanel panel = formPanel("Shopping Cart Checkout", ORANGE);
        orderGameIdField = addField(panel, "Game ID", 1);
        customerNameField = addField(panel, "Customer", 2);
        customerEmailField = addField(panel, "Email", 3);
        quantityField = addField(panel, "Quantity", 4);
        addButton(panel, "Add Selected Game To Cart", 5, TEAL, this::handleAddToCart);
        addButton(panel, "Checkout Cart", 6, GREEN, this::handleCheckoutCart);
        addButton(panel, "Clear Cart", 7, RED, this::handleClearCart);

        viewOrderIdField = addField(panel, "View Order ID", 8);
        addButton(panel, "View Receipt", 9, BLUE, this::handleViewOrder);
        cancelOrderIdField = addField(panel, "Cancel Order ID", 10);
        addButton(panel, "Cancel Selected Order", 11, RED, this::handleCancelOrder);
        return panel;
    }

    private JPanel buildSearchPanel() {
        JPanel panel = formPanel("Search And Save", TEAL);
        listGameIdField = addField(panel, "Game ID", 1);
        addButton(panel, "List Orders By Game", 2, BLUE, this::handleListOrdersByGame);
        addButton(panel, "Show All Orders", 3, BLUE, this::handleListAllOrders);
        addButton(panel, "Save Data", 4, GREEN, this::handleSaveData);
        addButton(panel, "Clear Details", 5, new Color(100, 109, 122), this::clearDetails);
        return panel;
    }

    private JPanel formPanel(String title, Color accentColor) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(199, 211, 226)),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)));
        panel.setBackground(Color.WHITE);

        JLabel label = new JLabel(title);
        label.setOpaque(true);
        label.setBackground(accentColor);
        label.setForeground(Color.WHITE);
        label.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        label.setFont(new Font("Segoe UI", Font.BOLD, 18));
        GridBagConstraints titleConstraints = constraints(0, 0);
        titleConstraints.gridwidth = 2;
        titleConstraints.fill = GridBagConstraints.HORIZONTAL;
        panel.add(label, titleConstraints);
        return panel;
    }

    private JPanel wrapWithTitle(String title, JScrollPane scrollPane) {
        JPanel panel = new JPanel(new BorderLayout(4, 4));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(204, 214, 225)),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));
        JLabel label = new JLabel(title);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(TEXT_DARK);
        panel.add(label, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buildStatusBar() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(2, 4, 0, 4));
        panel.setOpaque(false);
        statusLabel = new JLabel();
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        statusLabel.setForeground(TEXT_DARK);
        panel.add(statusLabel, BorderLayout.CENTER);
        return panel;
    }

    private JTextField addField(JPanel panel, String label, int row) {
        GridBagConstraints labelConstraints = constraints(0, row);
        labelConstraints.weightx = 0;
        JLabel fieldLabel = new JLabel(label);
        fieldLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        fieldLabel.setForeground(TEXT_MUTED_DARK);
        panel.add(fieldLabel, labelConstraints);

        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setForeground(TEXT_DARK);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(190, 203, 219)),
                BorderFactory.createEmptyBorder(5, 6, 5, 6)));
        GridBagConstraints fieldConstraints = constraints(1, row);
        fieldConstraints.weightx = 1;
        fieldConstraints.fill = GridBagConstraints.HORIZONTAL;
        panel.add(field, fieldConstraints);
        return field;
    }

    private void addButton(JPanel panel, String text, int row, Color color, Runnable action) {
        JButton button = new JButton(text);
        button.setFocusPainted(false);
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBorder(BorderFactory.createEmptyBorder(9, 12, 9, 12));
        button.addActionListener(event -> action.run());
        GridBagConstraints buttonConstraints = constraints(0, row);
        buttonConstraints.gridwidth = 2;
        buttonConstraints.fill = GridBagConstraints.HORIZONTAL;
        panel.add(button, buttonConstraints);
    }

    private GridBagConstraints constraints(int column, int row) {
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = column;
        constraints.gridy = row;
        constraints.insets = new Insets(7, 6, 7, 6);
        constraints.anchor = GridBagConstraints.WEST;
        return constraints;
    }

    private void handleAddGame() {
        try {
            double price = Double.parseDouble(priceField.getText().trim());
            int stock = Integer.parseInt(stockField.getText().trim());
            String message = service.addGame(gameIdField.getText(), titleField.getText(), genreField.getText(),
                    platformField.getText(), price, stock);
            refreshTables();
            showResult(message);
        } catch (NumberFormatException error) {
            showValidation("Price and stock must be valid numbers.");
        }
    }

    private void handleRemoveGame() {
        String message = service.removeGame(removeGameIdField.getText());
        refreshTables();
        showResult(message);
    }

    private void handleAddToCart() {
        try {
            int quantity = Integer.parseInt(quantityField.getText().trim());
            Game game = service.findGameById(orderGameIdField.getText());
            if (game == null) {
                showValidation("Select or enter a valid game ID before adding to cart.");
                return;
            }
            if (quantity <= 0) {
                showValidation("Quantity must be at least 1.");
                return;
            }
            if (quantity + getCartQuantity(game.getGameId()) > game.getStock()) {
                showValidation("The cart quantity is higher than available stock.");
                return;
            }
            if (addCartItem(game, quantity)) {
                refreshCartTable();
                showResult(game.getTitle() + " was added to the shopping cart.");
            }
        } catch (NumberFormatException error) {
            showValidation("Quantity must be a whole number.");
        }
    }

    private void handleCheckoutCart() {
        if (cartCount == 0) {
            showValidation("The shopping cart is empty.");
            return;
        }
        if (isBlank(customerNameField.getText()) || !isValidEmail(customerEmailField.getText())) {
            showValidation("Enter a customer name and a valid email before checkout.");
            return;
        }

        StringBuilder receipt = new StringBuilder("Checkout Complete\n\n");
        for (int index = 0; index < cartCount; index++) {
            CartItem item = cartItems[index];
            String message = service.bookGame(item.getGameId(), customerNameField.getText(),
                    customerEmailField.getText(), item.getQuantity());
            receipt.append(item.getTitle()).append(" x").append(item.getQuantity())
                    .append(" - ").append(message).append(System.lineSeparator());
        }
        clearCartItems();
        refreshTables();
        refreshCartTable();
        detailsArea.setText(receipt.toString());
        setStatus("Checkout finished and order records were saved.");
    }

    private void handleClearCart() {
        clearCartItems();
        refreshCartTable();
        showResult("Shopping cart cleared.");
    }

    private void handleViewOrder() {
        Order order = service.findOrderById(viewOrderIdField.getText());
        if (order == null) {
            showValidation("Order ID was not found.");
            return;
        }
        detailsArea.setText(order.toReceipt());
        setStatus("Showing receipt for " + order.getOrderId() + ".");
    }

    private void handleCancelOrder() {
        String message = service.cancelOrder(cancelOrderIdField.getText());
        refreshTables();
        showResult(message);
    }

    private void handleListOrdersByGame() {
        Order[] orders = service.listOrdersByGame(listGameIdField.getText());
        loadOrdersIntoTable(orders);
        detailsArea.setText(service.buildOrderListText(orders));
        setStatus("Showing " + orders.length + " order(s) for game ID " + listGameIdField.getText().trim() + ".");
    }

    private void handleListAllOrders() {
        loadOrdersIntoTable(service.getAllOrders());
        detailsArea.setText("Showing all saved orders.");
        setStatus("All orders are visible.");
    }

    private void handleSaveData() {
        service.saveAllData();
        showResult("Game and order files saved securely in the data folder.");
    }

    private void refreshTables() {
        loadGamesIntoTable(service.getAllGames());
        loadOrdersIntoTable(service.getAllOrders());
    }

    private void loadGamesIntoTable(Game[] games) {
        gameTableModel.setRowCount(0);
        for (Game game : games) {
            gameTableModel.addRow(new Object[] {
                    game.getGameId(),
                    game.getTitle(),
                    game.getGenre(),
                    game.getPlatform(),
                    "$" + String.format("%.2f", game.getPrice()),
                    game.getStock()
            });
        }
    }

    private void loadOrdersIntoTable(Order[] orders) {
        orderTableModel.setRowCount(0);
        for (Order order : orders) {
            orderTableModel.addRow(new Object[] {
                    order.getOrderId(),
                    order.getGameId(),
                    order.getGameTitle(),
                    order.getCustomerName(),
                    order.getQuantity(),
                    "$" + String.format("%.2f", order.getTotalPrice()),
                    order.getStatus()
            });
        }
    }

    private void refreshCartTable() {
        cartTableModel.setRowCount(0);
        double total = 0;
        int itemCount = 0;
        for (int index = 0; index < cartCount; index++) {
            CartItem item = cartItems[index];
            total += item.getLineTotal();
            itemCount += item.getQuantity();
            cartTableModel.addRow(new Object[] {
                    item.getGameId(),
                    item.getTitle(),
                    item.getQuantity(),
                    "$" + String.format("%.2f", item.getPrice()),
                    "$" + String.format("%.2f", item.getLineTotal())
            });
        }
        if (cartSummaryLabel != null) {
            cartSummaryLabel.setText("Cart: " + itemCount + " item(s) | $" + String.format("%.2f", total));
        }
    }

    private boolean addCartItem(Game game, int quantity) {
        for (int index = 0; index < cartCount; index++) {
            if (cartItems[index].getGameId().equalsIgnoreCase(game.getGameId())) {
                cartItems[index].addQuantity(quantity);
                return true;
            }
        }
        if (cartCount >= MAX_CART_ITEMS) {
            showValidation("The shopping cart is full.");
            return false;
        }
        cartItems[cartCount] = new CartItem(game.getGameId(), game.getTitle(), game.getPrice(), quantity);
        cartCount++;
        return true;
    }

    private int getCartQuantity(String gameId) {
        int quantity = 0;
        for (int index = 0; index < cartCount; index++) {
            if (cartItems[index].getGameId().equalsIgnoreCase(gameId)) {
                quantity += cartItems[index].getQuantity();
            }
        }
        return quantity;
    }

    private void clearCartItems() {
        for (int index = 0; index < cartCount; index++) {
            cartItems[index] = null;
        }
        cartCount = 0;
    }

    private void fillSelectedGameFields() {
        if (gameTable == null || gameTable.getSelectedRow() < 0) {
            return;
        }
        int row = gameTable.getSelectedRow();
        String gameId = gameTable.getValueAt(row, 0).toString();
        gameIdField.setText(gameId);
        removeGameIdField.setText(gameId);
        orderGameIdField.setText(gameId);
        listGameIdField.setText(gameId);
        if (quantityField.getText().trim().isEmpty()) {
            quantityField.setText("1");
        }
        setStatus("Selected game " + gameId + ". Add it to the cart when ready.");
    }

    private void fillSelectedOrderFields() {
        if (orderTable == null || orderTable.getSelectedRow() < 0) {
            return;
        }
        int row = orderTable.getSelectedRow();
        String orderId = orderTable.getValueAt(row, 0).toString();
        String gameId = orderTable.getValueAt(row, 1).toString();
        viewOrderIdField.setText(orderId);
        cancelOrderIdField.setText(orderId);
        listGameIdField.setText(gameId);
        Order order = service.findOrderById(orderId);
        if (order != null) {
            detailsArea.setText(order.toReceipt());
        }
        setStatus("Selected order " + orderId + ".");
    }

    private void clearDetails() {
        detailsArea.setText("");
        setStatus("Details panel cleared.");
    }

    private void showResult(String message) {
        setStatus(message);
        detailsArea.setText(message);
    }

    private void showValidation(String message) {
        setStatus(message);
        detailsArea.setText(message);
    }

    private void setStatus(String message) {
        statusLabel.setText(message);
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private boolean isValidEmail(String email) {
        return !isBlank(email) && email.contains("@") && email.contains(".");
    }

    private static class CartIconPanel extends JPanel {
        CartIconPanel() {
            setPreferredSize(new Dimension(56, 46));
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setColor(new Color(255, 255, 255, 235));
            g.setStroke(new BasicStroke(3));
            g.drawLine(8, 10, 16, 10);
            g.drawLine(16, 10, 22, 30);
            g.drawRoundRect(20, 17, 26, 15, 8, 8);
            g.setColor(ORANGE);
            g.fillOval(22, 34, 8, 8);
            g.fillOval(41, 34, 8, 8);
            g.dispose();
        }
    }
}
