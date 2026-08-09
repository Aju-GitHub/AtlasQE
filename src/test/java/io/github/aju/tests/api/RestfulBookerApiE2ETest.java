package io.github.aju.tests.api;

import io.github.aju.api.ApiClient;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class RestfulBookerApiE2ETest {

    @Test
    void shouldCompleteBookingCreateAndRetrieveWorkflow() {

        // 1. Authenticate
        String authBody = """
                {
                    "username": "admin",
                    "password": "password123"
                }
                """;

        Response authResponse = ApiClient.postToRestfulBooker(
                "/auth",
                authBody);

        assertEquals(200, authResponse.statusCode());

        String token = authResponse.jsonPath().getString("token");

        assertNotNull(token);

        // 2. Create booking
        String bookingBody = """
                {
                    "firstname": "AtlasQE",
                    "lastname": "Automation",
                    "totalprice": 250,
                    "depositpaid": true,
                    "bookingdates": {
                        "checkin": "2026-08-10",
                        "checkout": "2026-08-15"
                    },
                    "additionalneeds": "Breakfast"
                }
                """;

        Response bookingResponse = ApiClient.postToRestfulBooker(
                "/booking",
                bookingBody);

        assertEquals(200, bookingResponse.statusCode());

        Integer bookingId = bookingResponse.jsonPath().getInt("bookingid");

        assertNotNull(bookingId);

        // 3. Validate created booking data
        assertEquals(
                "AtlasQE",
                bookingResponse.jsonPath().getString("booking.firstname"));

        assertEquals(
                "Automation",
                bookingResponse.jsonPath().getString("booking.lastname"));

        // 3. Retrieve the created booking
        Response getResponse = ApiClient.getFromRestfulBooker(
                "/booking/" + bookingId);

        assertEquals(200, getResponse.statusCode());

        assertEquals(
                "AtlasQE",
                getResponse.jsonPath().getString("firstname"));

        assertEquals(
                "Automation",
                getResponse.jsonPath().getString("lastname"));

        assertEquals(
                250,
                getResponse.jsonPath().getInt("totalprice"));

        assertEquals(
                true,
                getResponse.jsonPath().getBoolean("depositpaid"));
    }
}