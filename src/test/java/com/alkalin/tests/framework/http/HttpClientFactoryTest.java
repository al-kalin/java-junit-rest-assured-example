
package com.alkalin.tests.framework.http;

import com.alkalin.core.http.HttpClientFactory;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests the HTTP client factory.
 */
class HttpClientFactoryTest {

    /**
     * Verifies that the factory creates a base request specification.
     */
    @Test
    void shouldCreateBaseSpecification() {
        HttpClientFactory factory = new HttpClientFactory();

        RequestSpecification specification = factory.createBaseSpecification();

        assertNotNull(
                specification,
                "Base request specification should not be null"
        );
    }
}

