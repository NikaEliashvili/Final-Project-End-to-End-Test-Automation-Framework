package framework.config;

public class Config {
    public static final String BASE_URL = "https://automationexercise.com";
    public static final String API_BASE_URL = "https://automationexercise.com/api";

    public static final int EXPLICIT_WAIT_SEC = 20;

    public static String browser() {
        return System.getProperty("browser", "chrome");
    }

    public static boolean headless() {
        return Boolean.parseBoolean(System.getProperty("headless", "false"));
    }
}
