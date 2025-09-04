package app;

public class LoggingApp {
    public static void main(String[] args) {
        org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(LoggingApp.class); log.info("Hello log");
    }
}
