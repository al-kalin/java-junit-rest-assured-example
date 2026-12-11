package com.alkalin.config;

import java.util.Properties;
import java.io.IOException;
import java.io.InputStream;

/**
 * Reads and provides access to framework configuration properties.
 */
public class ConfigReader {

    private final Properties properties = new Properties();

    /**
     * Creates a configuration reader and loads common and environment-specific properties.
     *
     * @throws IllegalArgumentException if the selected environment is not supported
     * @throws IllegalStateException if a configuration file cannot be loaded
     */
    public ConfigReader() {
        String environment = getEnvironment();

        validateEnvironment(environment);

        loadProperties("config/config.properties");
        loadProperties("config/environments/" + environment + ".properties");
    }

    /**
     * Loads properties from a classpath resource into the configuration.
     *
     * @param resourcePath path to the properties file relative to the classpath
     * @throws IllegalStateException if the resource cannot be found or loaded
     */
    private void loadProperties(String resourcePath) {
        try (InputStream inputStream = getClass()
                .getClassLoader()
                .getResourceAsStream(resourcePath)) {

            if (inputStream == null) {
                throw new IllegalStateException(
                        "Configuration file not found: " + resourcePath
                );
            }

            properties.load(inputStream);

        } catch (IOException exception) {
            throw new IllegalStateException(
                    "Failed to load configuration file: " + resourcePath,
                    exception
            );
        }
    }

    /**
     * Returns the selected execution environment.
     *
     * @return the environment name, or "qa" if no environment was specified
     */
    private String getEnvironment() {
        return System.getProperty("environment", "qa");
    }

    /**
     * Validates that the selected environment is supported.
     *
     * @param environment the environment name to validate
     * @throws IllegalArgumentException if the environment is not supported
     */
    private void validateEnvironment(String environment) {
        if (!environment.matches("qa|staging|production")) {
            throw new IllegalArgumentException(
                    "Unsupported environment: " + environment
                            + ". Supported environments: qa, staging, production"
            );
        }
    }

    /**
     * Returns the configuration value associated with the specified key.
     *
     * @param key the configuration property key
     * @return the property value, or null if the key is not found
     */
    public String getProperty(String key) {
        return properties.getProperty(key);
    }
}
