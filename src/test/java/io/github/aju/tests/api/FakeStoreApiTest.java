package io.github.aju.tests.api;

import io.github.aju.api.ApiClient;
import io.github.aju.api.ApiConfig;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public final class FakeStoreApiTest {

    @Test
    void shouldRetrieveProductsSuccessfully() {

        Response response = ApiClient.get(
                ApiConfig.FAKE_STORE_BASE_URL,
                "/products");

        // HTTP validation
        assertEquals(200, response.statusCode());

        // Response validation
        assertFalse(response.jsonPath().getList("$").isEmpty());

        // Schema / field validation
        assertNotNull(response.jsonPath().get("[0].id"));
        assertNotNull(response.jsonPath().get("[0].title"));
        assertNotNull(response.jsonPath().get("[0].price"));
        assertNotNull(response.jsonPath().get("[0].category"));
    }

    @Test
    void shouldCreateProductSuccessfully() {

        String requestBody = """
                {
                    "title": "AtlasQE Test Product",
                    "price": 99.99,
                    "description": "Product created by AtlasQE API automation",
                    "image": "https://example.com/product.jpg",
                    "category": "electronics"
                }
                """;

        Response response = ApiClient.post(
                ApiConfig.FAKE_STORE_BASE_URL,
                "/products",
                requestBody);

        assertEquals(201, response.statusCode());

        assertNotNull(response.jsonPath().get("id"));
        assertEquals(
                "AtlasQE Test Product",
                response.jsonPath().getString("title"));
    }

    @Test
    void shouldUpdateProductSuccessfully() {

        String requestBody = """
                {
                    "title": "AtlasQE Updated Product",
                    "price": 109.99,
                    "description": "Updated by AtlasQE API automation",
                    "image": "https://example.com/updated-product.jpg",
                    "category": "electronics"
                }
                """;

        Response response = ApiClient.put(
                ApiConfig.FAKE_STORE_BASE_URL,
                "/products/1",
                requestBody);

        assertEquals(200, response.statusCode());

        assertEquals(
                "AtlasQE Updated Product",
                response.jsonPath().getString("title"));

        assertEquals(
                109.99,
                response.jsonPath().getDouble("price"));
    }

    @Test
    void shouldDeleteProductSuccessfully() {

        Response response = ApiClient.delete(
                ApiConfig.FAKE_STORE_BASE_URL,
                "/products/1");

        assertEquals(200, response.statusCode());

        assertNotNull(response.jsonPath().get("id"));
    }
}