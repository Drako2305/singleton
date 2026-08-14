    public class ApplicationLogger {
    private static ApplicationLogger instance;

    private ApplicationLogger() {
    }

    public static ApplicationLogger getInstance() {
        if (instance == null) {
            instance = new ApplicationLogger();
        }
        return instance;
    }
}