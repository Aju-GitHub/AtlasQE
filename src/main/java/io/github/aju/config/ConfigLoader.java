package io.github.aju.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Loads and provides access to AtlasQE framework configuration.
 *
 * Environment variables override values defined in config.properties.
 */
public final class ConfigLoader {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream inputStream = ConfigLoader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (inputStream == null) {
                throw new RuntimeException("config.properties file not found.");
            }

            PROPERTIES.load(inputStream);

        } catch (IOException exception) {
            throw new RuntimeException(
                    "Failed to load configuration.",
                    exception);
        }
    }

    private ConfigLoader() {
        // Prevent instantiation
    }

    public static String get(String key) {

        String environmentKey = "ATLASQE_" + key
                .replace(".", "_")
                .toUpperCase();

        String environmentValue = System.getenv(environmentKey);

        if (environmentValue != null && !environmentValue.isBlank()) {
            return environmentValue;
        }

        return PROPERTIES.getProperty(key);
    }
}