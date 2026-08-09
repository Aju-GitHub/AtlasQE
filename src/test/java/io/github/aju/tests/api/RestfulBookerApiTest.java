package io.github.aju.tests.api;

import io.github.aju.api.ApiClient;
import io.github.aju.api.ApiConfig;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public final class RestfulBookerApiTest {

    @Test
    void shouldVerifyRestfulBookerHealthSuccessfully() {

        Response response = ApiClient.get(
                ApiConfig.RESTFUL_BOOKER_BASE_URL,
                "/ping");

        assertEquals(201, response.statusCode());
        assertEquals("Created", response.asString());
    }

    @Test
    void shouldCreateAuthenticationTokenSuccessfully() {

        String requestBody = """
                {
                    "username": "admin",
                    "password": "password123"
                }
                """;

        Response response = ApiClient.post(
                ApiConfig.RESTFUL_BOOKER_BASE_URL,
                "/auth",
                requestBody);

        assertEquals(200, response.statusCode());

        String token = response.jsonPath().getString("token");

        assertNotNull(token);
    }

    @Test
    void shouldCreateBookingSuccessfully() {

        String requestBody = """
                {
                    "firstname": "AtlasQE",
                    "lastname": "Tester",
                    "totalprice": 250,
                    "depositpaid": true,
                    "bookingdates": {
                        "checkin": "2026-09-01",
                        "checkout": "2026-09-05"
                    },
                    "additionalneeds": "Breakfast"
                }
                """;

        Response response = ApiClient.post(
                ApiConfig.RESTFUL_BOOKER_BASE_URL,
                "/booking",
                requestBody);

        assertEquals(200, response.statusCode());

        Integer bookingId = response.jsonPath().getInt("bookingid");

        assertNotNull(bookingId);

        assertEquals(
                "AtlasQE",
                response.jsonPath().getString("booking.firstname"));

        assertEquals(
                "Tester",
                response.jsonPath().getString("booking.lastname"));

        assertEquals(
                250,
                response.jsonPath().getInt("booking.totalprice"));

        assertEquals(
                true,
                response.jsonPath().getBoolean("booking.depositpaid"));

        assertEquals(
                "2026-09-01",
                response.jsonPath().getString("booking.bookingdates.checkin"));

        assertEquals(
                "2026-09-05",
                response.jsonPath().getString("booking.bookingdates.checkout"));
    }

    @Test
    void shouldRetrieveBookingSuccessfully() {

        Response response = ApiClient.get(
                ApiConfig.RESTFUL_BOOKER_BASE_URL,
                "/booking/1");

        assertEquals(200, response.statusCode());

        assertNotNull(response.jsonPath().getString("firstname"));
        assertNotNull(response.jsonPath().getString("lastname"));
        assertNotNull(response.jsonPath().get("totalprice"));
        assertNotNull(response.jsonPath().get("depositpaid"));
        assertNotNull(response.jsonPath().getString("bookingdates.checkin"));
        assertNotNull(response.jsonPath().getString("bookingdates.checkout"));
    }
}