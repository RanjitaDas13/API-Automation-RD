package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class RestUtils {

    public static Response getRequest(String endpoint) {
        return RestAssured.given()
                .when()
                .get(endpoint);
    }
}
