package Singleton_Pattern;

public class LoggerService {
    private static LoggerService loggerService = new LoggerService();

    private LoggerService() {
        System.out.println("Logger service initialized!!!");
    }

    private static LoggerService getLoggerService() {
        return loggerService;
    }

    public void log(String message) {
        System.out.println("LOG: " + message);
    }

    public void warn(String message) {
        System.out.println("WARN: " + message);
    }

    public void error(String message) {
        System.out.println("ERROR: " + message);
    }

    public static void main(String[] args) {
        LoggerService loggerService = LoggerService.getLoggerService();
        loggerService.log("Logger started.");
        loggerService.warn("Potential issue detected.");
        loggerService.error("Critical error occurred.");
    }
}
