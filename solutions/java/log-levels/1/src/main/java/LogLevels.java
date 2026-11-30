public class LogLevels {
    
    public static String message(String logLine) {

        String message = logLine.substring(logLine.indexOf(":") + 1).trim();
        return message;
        
    }

    public static String logLevel(String logLine) {

        String level = logLine.substring(
        logLine.indexOf("[") + 1,
        logLine.indexOf("]")
    );

    return level.toLowerCase();
    }

    public static String reformat(String logLine) {
        return message(logLine) + " (" + logLevel(logLine) + ")";
    }
}
