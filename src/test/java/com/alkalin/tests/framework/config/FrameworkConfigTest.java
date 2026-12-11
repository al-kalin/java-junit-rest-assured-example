package com.alkalin.tests.framework.config;

import com.alkalin.config.FrameworkConfig;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests framework configuration settings.
 */
class FrameworkConfigTest {

    /**
     * Verifies that framework configuration provides expected values.
     */
    @Test
    void shouldProvideExpectedConfigurationValues() {
        FrameworkConfig config = new FrameworkConfig();

        assertEquals(
                "https://restful-booker.herokuapp.com",
                config.getRestfulBookerBaseUrl(),
                "Restful Booker base URL should match the QA configuration"
        );

        assertEquals(
                "https://gorest.co.in",
                config.getGoRestBaseUrl(),
                "GoREST base URL should match the QA configuration"
        );

        assertEquals(
                5000,
                config.getConnectionTimeout(),
                "Connection timeout should be 5000 milliseconds"
        );

        assertEquals(
                10000,
                config.getResponseTimeout(),
                "Response timeout should be 10000 milliseconds"
        );
    }
}