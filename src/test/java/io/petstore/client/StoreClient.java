package io.petstore.client;

import io.petstore.model.Order;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class StoreClient {

    private final RequestSpecification requestSpecification;

    public StoreClient(RequestSpecification requestSpecification) {
        this.requestSpecification = requestSpecification;
    }

    public Response getInventory() {
        return RestAssured.given()
                .spec(requestSpecification)
                .when()
                .get("/store/inventory");
    }

    public Response placeOrder(Order order) {
        return RestAssured.given()
                .spec(requestSpecification)
                .body(order)
                .when()
                .post("/store/order");
    }

    public Response getOrderById(Long orderId) {
        return RestAssured.given()
                .spec(requestSpecification)
                .pathParam("orderId", orderId)
                .when()
                .get("/store/order/{orderId}");
    }

    public Response deleteOrder(Long orderId) {
        return RestAssured.given()
                .spec(requestSpecification)
                .pathParam("orderId", orderId)
                .when()
                .delete("/store/order/{orderId}");
    }
}
