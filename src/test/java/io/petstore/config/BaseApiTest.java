package io.petstore.config;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;

import static io.restassured.http.ContentType.JSON;

public abstract class BaseApiTest {

    protected static final String BASE_URL = "https://petstore.swagger.io/v2";
    private static RequestSpecification requestSpecification;

    @BeforeAll
    static void configureRestAssured() {
        RestAssured.baseURI = BASE_URL;
        requestSpecification = new RequestSpecBuilder()
                .setBaseUri(BASE_URL)
                .setContentType(JSON)
                .setAccept(JSON)
                .addFilter(new AllureRestAssured())
                .build();
    }

    protected RequestSpecification requestSpec() {
        return requestSpecification;
    }
}
