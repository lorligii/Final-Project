public class CartItem {
    private String gameId;
    private String title;
    private double price;
    private int quantity;

    public CartItem(String gameId, String title, double price, int quantity) {
        this.gameId = gameId;
        this.title = title;
        this.price = price;
        this.quantity = quantity;
    }

    public String getGameId() {
        return gameId;
    }

    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void addQuantity(int addedQuantity) {
        quantity += addedQuantity;
    }

    public double getLineTotal() {
        return price * quantity;
    }
}
