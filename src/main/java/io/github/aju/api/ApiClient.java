package io.github.aju.api;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public final class ApiClient {

    private ApiClient() {
    }

    public static Response get(String baseUrl, String endpoint) {

        return given()
                .when()
                .get(baseUrl + endpoint);
    }

    public static Response post(
            String baseUrl,
            String endpoint,
            Object body) {

        return given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post(baseUrl + endpoint);
    }

    public static Response put(
            String baseUrl,
            String endpoint,
            Object body) {

        return given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .put(baseUrl + endpoint);
    }

    public static Response delete(
            String baseUrl,
            String endpoint) {

        return given()
                .when()
                .delete(baseUrl + endpoint);
    }

    public static Response postToRestfulBooker(String endpoint, Object body) {

        return given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post(ApiConfig.RESTFUL_BOOKER_BASE_URL + endpoint);
    }

    public static Response getFromRestfulBooker(String endpoint) {

        return given()
                .header("Accept", "application/json")
                .when()
                .get(ApiConfig.RESTFUL_BOOKER_BASE_URL + endpoint);
    }
}