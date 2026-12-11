package com.alkalin.core.http;

import com.alkalin.config.FrameworkConfig;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

import java.time.Duration;

/**
 * Creates configured HTTP request specifications for API clients.
 */
public class HttpClientFactory {

    private final FrameworkConfig frameworkConfig;

    /**
     * Creates an HTTP client factory using framework configuration.
     */
    public HttpClientFactory() {
        this.frameworkConfig = new FrameworkConfig();
    }

    /**
     * Creates a base HTTP request specification with common settings.
     *
     * @return a configured base request specification
     */
    public RequestSpecification createBaseSpecification() {
        return new RequestSpecBuilder()
                .setConfig(
                        io.restassured.config.RestAssuredConfig.config()
                                .httpClient(
                                        io.restassured.config.HttpClientConfig.httpClientConfig()
                                                .connectTimeout(
                                                        Duration.ofMillis(
                                                                frameworkConfig.getConnectionTimeout()
                                                        )
                                                )
                                                .readTimeout(
                                                        Duration.ofMillis(
                                                                frameworkConfig.getResponseTimeout()
                                                        )
                                                )
                                )
                )
                .build();
    }
}
