package io.tana.bootcamp.api;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import org.junit.jupiter.api.Test;

public class LegacyToolshopApiTest {

    private static final String BASE_URL =
            "https://api.practicesoftwaretesting.com";

    @Test
    void productsReturnOk() {
        given()
            .when().get(BASE_URL + "/products")
            .then().statusCode(200);
    }

    @Test
    void firstProductHasAnId() {
        given()
            .when().get(BASE_URL + "/products")
            .then()
            .statusCode(200)
            .body("data[0].id", notNullValue());
    }

    @Test
    void firstProductCanBeRetrieved() {
        String firstProductId =
            given()
                .when().get(BASE_URL + "/products")
                .then()
                .statusCode(200)
                .extract().path("data[0].id");

        given()
            .when().get(BASE_URL + "/products/" + firstProductId)
            .then()
            .statusCode(200)
            .body("id", equalTo(firstProductId));
    }

    @Test
    void productCountIsGreaterThanZero() {
        given()
            .when().get(BASE_URL + "/products")
            .then()
            .statusCode(200)
            .body("total", greaterThan(0));
    }

    @Test
    void brandsReturnOk() {
        given()
            .when().get(BASE_URL + "/brands")
            .then()
            .statusCode(200)
            .body(notNullValue());
    }

    @Test
    void categoriesReturnOk() {
        given()
            .when().get(BASE_URL + "/categories")
            .then()
            .statusCode(200);
    }

    @Test
    void searchWorks() {
        given()
            .queryParam("q", "hammer")
            .when().get(BASE_URL + "/products/search")
            .then()
            .statusCode(200);
    }
}