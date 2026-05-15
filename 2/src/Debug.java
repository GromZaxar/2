public class Debug {
    private static boolean debugEnabled = true;

    public static void debug(String message) {
        if (debugEnabled) {
            System.out.println("[DEBUG] " + message);
        }
    }

    public static void setDebugEnabled(boolean enabled) {
        debugEnabled = enabled;
    }
}
