class Configuration {
    static String appName;
    static String version;
    static int maxSessions;

    static {
        appName = "MyApplication";
        version = "1.0";
        maxSessions = 100;

        System.out.println("Configuration Initialized");
    }

    static void display() {
        System.out.println("App Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Max Sessions: " + maxSessions);
    }

    static boolean supportsVersion(String v) {
        return version.equals(v);
    }
}

public class ApplicationManagement {
    public static void main(String[] args) {
        Configuration.display();

        System.out.println(
            Configuration.supportsVersion("1.0")
        );

        System.out.println(
            Configuration.supportsVersion("2.0")
        );
    }
}