package Bai1;

class AppConfig {
    private static AppConfig instance;

    private String appName;
    private String version;
    private String logLevel;

    private AppConfig() {
        appName = "MyApp";
        version = "1.0";
        logLevel = "INFO";
    }

    public static synchronized AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    public String getAppName() {
        return appName;
    }

    public String getVersion() {
        return version;
    }

    public String getLogLevel() {
        return logLevel;
    }
}

public class Main {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            AppConfig config = AppConfig.getInstance();
            System.out.println("Thread 1: " + config.hashCode());
        });

        Thread t2 = new Thread(() -> {
            AppConfig config = AppConfig.getInstance();
            System.out.println("Thread 2: " + config.hashCode());
        });

        t1.start();
        t2.start();
    }
}
