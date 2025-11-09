import manager.DatabaseManager;

public class Main {
    public static void main(String[] args) {
        DatabaseManager manager = new DatabaseManager();
        manager.createConnection();
    }
}
