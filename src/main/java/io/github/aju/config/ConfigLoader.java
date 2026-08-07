package io.github.aju.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Loads and provides access to AtlasQE framework configuration.
 */
public final class ConfigLoader {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream inputStream = ConfigLoader.class.getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (inputStream == null) {
                throw new RuntimeException("config.properties file not found.");
            }

            PROPERTIES.load(inputStream);

        } catch (IOException exception) {
            throw new RuntimeException("Failed to load configuration.", exception);
        }
    }

    private ConfigLoader() {
        // Prevent instantiation
    }

    public static String get(String key) {
        return PROPERTIES.getProperty(key);
    }
}