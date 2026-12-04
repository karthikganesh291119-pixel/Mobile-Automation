package framework.config;

import java.io.InputStream;
import java.util.Properties;

public final class Config {
    private static final Properties PROPERTIES = load();

    private static Properties load() {
        String platform = System.getProperty("platform", System.getenv().getOrDefault("PLATFORM", "android")).toLowerCase();
        Properties properties = new Properties();
        try (InputStream stream = Config.class.getClassLoader().getResourceAsStream("config/" + platform + ".properties")) {
            if (stream == null) throw new IllegalArgumentException("Missing config for platform: " + platform);
            properties.load(stream);
        } catch (Exception e) { throw new IllegalStateException("Unable to load configuration", e); }
        return properties;
    }

    public static String get(String key) {
        String override = System.getProperty(key);
        if (override == null) override = System.getenv(key.replace('.', '_').toUpperCase());
        return override == null ? PROPERTIES.getProperty(key) : override;
    }

    public static String platform() { return get("platform"); }
}
