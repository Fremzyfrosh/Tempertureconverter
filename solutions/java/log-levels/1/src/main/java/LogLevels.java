public class LogLevels {
    
    public static String message(String logLine) {
       int colon = logLine.indexOf(":");
        String text = logLine.substring(colon + 1);  
        return text.trim();
    }

    public static String logLevel(String logLine) {
       int close = logLine.indexOf("]");
        String level = logLine.substring(1, close);
        return level.toLowerCase();
    }
       public static String reformat(String logLine) {
    return message(logLine) + " (" + logLevel(logLine) + ")";
}
}
