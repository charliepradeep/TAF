package core.strings;

import java.io.InputStream;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

public final class StringManager {

    private static final Map<String, Properties> CACHE = new ConcurrentHashMap<>();

    private StringManager() {}

    public static String get(StringType type, String screen, String key) {
        Properties props = CACHE.computeIfAbsent(
                cacheKey(type, screen),
                k -> load(type, screen)
        );

        String value = props.getProperty(key);
        if (value == null) {
            throw new RuntimeException(
                    "String key not found: " + key +
                            " | type=" + type +
                            " | screen=" + screen
            );
        }
        return value;
    }

    private static Properties load(StringType type, String screen) {
        Properties merged = new Properties();
        String env = System.getProperty("env", "qa");
        String base = "strings/" + type.name().toLowerCase();

        loadIfExists(merged, base + "/common.properties");
        loadIfExists(merged, base + "/" + screen + ".properties");
        loadIfExists(merged, "strings/overrides/" + env + "/" +
                type.name().toLowerCase() + "/" + screen + ".properties");

        return merged;
    }

    private static void loadIfExists(Properties target, String path) {
        try (InputStream is = StringManager.class
                .getClassLoader().getResourceAsStream(path)) {
            if (is != null) target.load(is);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load: " + path, e);
        }
    }

    private static String cacheKey(StringType type, String screen) {
        return type + ":" + screen;
    }
}
