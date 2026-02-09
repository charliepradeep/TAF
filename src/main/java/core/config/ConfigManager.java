package core.config;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Optional;
import java.util.Properties;

public class ConfigManager {


    private static Properties props = new Properties();


    static {
        String env = System.getProperty("env", "qa");
        try (InputStream is = new FileInputStream("src/test/resources/config/" + env + ".properties")) {
            props.load(is);
        } catch (Exception e) {
            throw new RuntimeException("Config load failed", e);
        }
    }

    public static Optional<String> getOptional(String key) {
        return Optional.ofNullable(props.getProperty(key));
    }

    public static String get(String key) {
        return props.getProperty(key);
    }

    public static String get(String key, String defaultValue) {
        return props.getProperty(key, defaultValue);
    }

    public static boolean getBoolean(String key) {
        return getBoolean(key, false);
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        String value = props.getProperty(key);
        return value != null ? Boolean.parseBoolean(value) : defaultValue;
    }
}
