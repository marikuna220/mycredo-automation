package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new IllegalStateException("config.properties ვერ მოიძებნა classpath-ზე");
            }
            PROPERTIES.load(input);
        } catch (IOException e) {
            throw new IllegalStateException("config.properties-ის წაკითხვა ვერ მოხერხდა", e);
        }
    }

    private ConfigReader() {
    }

    public static String get(String key) {
        String value = PROPERTIES.getProperty(key);
        if (value == null) {
            throw new IllegalArgumentException("Config key ვერ მოიძებნა: " + key);
        }
        return value;
    }

    public static String getBaseUrl() {
        return get("baseUrl");
    }

    public static String getOldSiteUrlPart() {
        return get("oldSiteUrlPart");
    }

    public static String getBrowser() {
        return get("browser");
    }

    public static int getExplicitWaitSeconds() {
        return Integer.parseInt(get("explicitWaitSeconds"));
    }

    public static int getCredentialsErrorTimeoutSeconds() {
        return Integer.parseInt(get("credentialsErrorTimeoutSeconds"));
    }

    public static String getApiBaseUrl() {
        return get("apiBaseUrl");
    }
}