package bdproxy;

public class RealDatabase implements Database {
    @Override
    public void connect(String dbName) {
        System.out.println("Connected to " + dbName);
    }
}
