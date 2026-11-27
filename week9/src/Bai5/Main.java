package Bai5;

class Logger {
    private static Logger instance;

    private Logger() {
    }

    public static synchronized Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String msg) {
        System.out.println("Log: " + msg);
    }
}

interface Export {
    void export();
}

class PdfExport implements Export {
    @Override
    public void export() {
        System.out.println("Export PDF");
    }
}

class ExcelExport implements Export {
    @Override
    public void export() {
        System.out.println("Export Excel");
    }
}

abstract class ExportFactory {
    public abstract Export createExport();
}

class PdfFactory extends ExportFactory {
    @Override
    public Export createExport() {
        return new PdfExport();
    }
}

class ExcelFactory extends ExportFactory {
    @Override
    public Export createExport() {
        return new ExcelExport();
    }
}

class OldPlayer {
    void playFile(String name) {
    }
}

interface Player {
    void play(String name);
}

class PlayerAdapter implements Player {
    private OldPlayer oldPlayer = new OldPlayer();

    @Override
    public void play(String name) {
        oldPlayer.playFile(name);
        System.out.println("Playing: " + name);
    }
}

class Config implements Cloneable {
    private String name;
    private String version;

    public Config(String name, String version) {
        this.name = name;
        this.version = version;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public Config clone() {
        return new Config(name, version);
    }

    public void display() {
        System.out.println(name + " - " + version);
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Singleton ===");

        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        logger1.log("Hello");
        System.out.println(logger1 == logger2);

        System.out.println("\n=== Factory Method ===");

        ExportFactory factory = new PdfFactory();
        Export pdf = factory.createExport();
        pdf.export();

        factory = new ExcelFactory();
        Export excel = factory.createExport();
        excel.export();

        System.out.println("\n=== Adapter ===");

        Player player = new PlayerAdapter();
        player.play("music.mp3");

        System.out.println("\n=== Prototype ===");

        Config original = new Config("Original", "1.0");
        Config copy = original.clone();

        copy.setName("New Config");

        original.display();
        copy.display();
    }
}