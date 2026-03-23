package bdproxy;

public class DatabaseProxy implements Database {
    private final String address = "localhost:8080";
    private final RealDatabase realDatabase;

    public DatabaseProxy() {
        this.realDatabase = new RealDatabase();
    }

    @Override
    public void connect(String dbName) {
        // Прокси формирует полный URL и передает его в реальный объект
        String fullUrl = address + "/" + dbName;
        realDatabase.connect(fullUrl);
    }
}
