import java.util.Objects;

public class Game {
    private String gameId;
    private String title;
    private String genre;
    private String platform;
    private double price;
    private int stock;

    public Game(String gameId, String title, String genre, String platform, double price, int stock) {
        this.gameId = gameId;
        this.title = title;
        this.genre = genre;
        this.platform = platform;
        this.price = price;
        this.stock = stock;
    }

    public String getGameId() {
        return gameId;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public String getPlatform() {
        return platform;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String toFileRecord() {
        return SafeFileCodec.encode(gameId) + "\t"
                + SafeFileCodec.encode(title) + "\t"
                + SafeFileCodec.encode(genre) + "\t"
                + SafeFileCodec.encode(platform) + "\t"
                + price + "\t"
                + stock;
    }

    public static Game fromFileRecord(String record) {
        String[] parts = record.split("\t", -1);
        if (parts.length != 6) {
            throw new IllegalArgumentException("Invalid game record.");
        }
        return new Game(
                SafeFileCodec.decode(parts[0]),
                SafeFileCodec.decode(parts[1]),
                SafeFileCodec.decode(parts[2]),
                SafeFileCodec.decode(parts[3]),
                Double.parseDouble(parts[4]),
                Integer.parseInt(parts[5]));
    }

    @Override
    public String toString() {
        return gameId + " | " + title + " | " + genre + " | " + platform
                + " | $" + String.format("%.2f", price) + " | Stock: " + stock;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Game game)) {
            return false;
        }
        return gameId.equalsIgnoreCase(game.gameId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(gameId.toLowerCase());
    }
}
