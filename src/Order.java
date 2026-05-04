import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Order {
    private static final DateTimeFormatter DISPLAY_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private String orderId;
    private String gameId;
    private String gameTitle;
    private String customerName;
    private String customerEmail;
    private int quantity;
    private double totalPrice;
    private String status;
    private LocalDateTime orderDate;

    public Order(String orderId, String gameId, String gameTitle, String customerName,
            String customerEmail, int quantity, double totalPrice, String status, LocalDateTime orderDate) {
        this.orderId = orderId;
        this.gameId = gameId;
        this.gameTitle = gameTitle;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.status = status;
        this.orderDate = orderDate;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getGameId() {
        return gameId;
    }

    public String getGameTitle() {
        return gameTitle;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void cancel() {
        status = "Cancelled";
    }

    public boolean isActive() {
        return "Active".equalsIgnoreCase(status);
    }

    public String toFileRecord() {
        return SafeFileCodec.encode(orderId) + "\t"
                + SafeFileCodec.encode(gameId) + "\t"
                + SafeFileCodec.encode(gameTitle) + "\t"
                + SafeFileCodec.encode(customerName) + "\t"
                + SafeFileCodec.encode(customerEmail) + "\t"
                + quantity + "\t"
                + totalPrice + "\t"
                + SafeFileCodec.encode(status) + "\t"
                + SafeFileCodec.encode(orderDate.toString());
    }

    public static Order fromFileRecord(String record) {
        String[] parts = record.split("\t", -1);
        if (parts.length != 9) {
            throw new IllegalArgumentException("Invalid order record.");
        }
        return new Order(
                SafeFileCodec.decode(parts[0]),
                SafeFileCodec.decode(parts[1]),
                SafeFileCodec.decode(parts[2]),
                SafeFileCodec.decode(parts[3]),
                SafeFileCodec.decode(parts[4]),
                Integer.parseInt(parts[5]),
                Double.parseDouble(parts[6]),
                SafeFileCodec.decode(parts[7]),
                LocalDateTime.parse(SafeFileCodec.decode(parts[8])));
    }

    public String toReceipt() {
        return "Order ID: " + orderId
                + "\nGame: " + gameTitle + " (" + gameId + ")"
                + "\nCustomer: " + customerName
                + "\nEmail: " + customerEmail
                + "\nQuantity: " + quantity
                + "\nTotal: $" + String.format("%.2f", totalPrice)
                + "\nStatus: " + status
                + "\nDate: " + orderDate.format(DISPLAY_FORMAT);
    }

    @Override
    public String toString() {
        return orderId + " | " + gameTitle + " | " + customerName
                + " | Qty: " + quantity + " | $" + String.format("%.2f", totalPrice)
                + " | " + status;
    }
}
