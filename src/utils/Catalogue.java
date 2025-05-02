package utils;

//singleton logger
public class Catalogue {
    private static Catalogue instance;

    private Catalogue() {}

    public static synchronized Catalogue getInstance() {
        if (instance == null) {
            instance = new Catalogue();
        }
        return instance;
    }

    public static synchronized void log(String message) {
        System.out.println("[" + java.time.LocalDateTime.now() + "] " + message);
    }
}
