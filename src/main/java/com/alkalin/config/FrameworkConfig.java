package com.alkalin.config;

/**
 * Provides typed access to framework configuration settings.
 */
public class FrameworkConfig {

    private final ConfigReader configReader;

    /**
     * Creates framework configuration using the default configuration reader.
     */
    public FrameworkConfig() {
        this.configReader = new ConfigReader();
    }

    /**
     * Returns the base URL of the Restful Booker API.
     *
     * @return the Restful Booker API base URL
     */
    public String getRestfulBookerBaseUrl() {
        return configReader.getProperty("restfulbooker.base-url");
    }

    /**
     * Returns the base URL of the GoREST API.
     *
     * @return the GoREST API base URL
     */
    public String getGoRestBaseUrl() {
        return configReader.getProperty("gorest.base-url");
    }

    /**
     * Returns the HTTP connection timeout in milliseconds.
     *
     * @return the HTTP connection timeout
     */
    public int getConnectionTimeout() {
        return Integer.parseInt(
                configReader.getProperty("http.connection-timeout")
        );
    }

    /**
     * Returns the HTTP response timeout in milliseconds.
     *
     * @return the HTTP response timeout
     */
    public int getResponseTimeout() {
        return Integer.parseInt(
                configReader.getProperty("http.response-timeout")
        );
    }


}
