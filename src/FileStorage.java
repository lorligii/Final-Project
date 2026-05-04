import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileStorage {
    private static final String DATA_FOLDER = "data";
    private static final String GAMES_FILE = DATA_FOLDER + File.separator + "games.dat";
    private static final String ORDERS_FILE = DATA_FOLDER + File.separator + "orders.dat";

    public Game[] loadGames() {
        ensureDataFolder();
        Game[] loadedGames = new Game[GameStoreService.MAX_GAMES];
        int count = 0;
        File file = new File(GAMES_FILE);
        if (!file.exists()) {
            return loadedGames;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null && count < loadedGames.length) {
                if (!line.isBlank()) {
                    loadedGames[count] = Game.fromFileRecord(line);
                    count++;
                }
            }
        } catch (IOException | IllegalArgumentException error) {
            System.err.println("Unable to load games: " + error.getMessage());
        }
        return loadedGames;
    }

    public Order[] loadOrders() {
        ensureDataFolder();
        Order[] loadedOrders = new Order[GameStoreService.MAX_ORDERS];
        int count = 0;
        File file = new File(ORDERS_FILE);
        if (!file.exists()) {
            return loadedOrders;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null && count < loadedOrders.length) {
                if (!line.isBlank()) {
                    loadedOrders[count] = Order.fromFileRecord(line);
                    count++;
                }
            }
        } catch (IOException | IllegalArgumentException error) {
            System.err.println("Unable to load orders: " + error.getMessage());
        }
        return loadedOrders;
    }

    public void saveGames(Game[] games, int gameCount) {
        ensureDataFolder();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(GAMES_FILE))) {
            for (int index = 0; index < gameCount; index++) {
                writer.write(games[index].toFileRecord());
                writer.newLine();
            }
        } catch (IOException error) {
            throw new IllegalStateException("Unable to save games.", error);
        }
    }

    public void saveOrders(Order[] orders, int orderCount) {
        ensureDataFolder();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ORDERS_FILE))) {
            for (int index = 0; index < orderCount; index++) {
                writer.write(orders[index].toFileRecord());
                writer.newLine();
            }
        } catch (IOException error) {
            throw new IllegalStateException("Unable to save orders.", error);
        }
    }

    private void ensureDataFolder() {
        File folder = new File(DATA_FOLDER);
        if (!folder.exists() && !folder.mkdirs()) {
            throw new IllegalStateException("Unable to create data folder.");
        }
    }
}
