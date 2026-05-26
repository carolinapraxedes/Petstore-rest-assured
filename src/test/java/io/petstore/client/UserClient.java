package io.petstore.client;

import io.petstore.model.User;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.List;

public class UserClient {

    private final RequestSpecification requestSpecification;

    public UserClient(RequestSpecification requestSpecification) {
        this.requestSpecification = requestSpecification;
    }

    public Response createUser(User user) {
        return RestAssured.given()
                .spec(requestSpecification)
                .body(user)
                .when()
                .post("/user");
    }

    public Response createUsersWithArray(List<User> users) {
        return RestAssured.given()
                .spec(requestSpecification)
                .body(users)
                .when()
                .post("/user/createWithArray");
    }

    public Response createUsersWithList(List<User> users) {
        return RestAssured.given()
                .spec(requestSpecification)
                .body(users)
                .when()
                .post("/user/createWithList");
    }

    public Response getUserByUsername(String username) {
        return RestAssured.given()
                .spec(requestSpecification)
                .pathParam("username", username)
                .when()
                .get("/user/{username}");
    }

    public Response updateUser(String username, User user) {
        return RestAssured.given()
                .spec(requestSpecification)
                .pathParam("username", username)
                .body(user)
                .when()
                .put("/user/{username}");
    }

    public Response deleteUser(String username) {
        return RestAssured.given()
                .spec(requestSpecification)
                .pathParam("username", username)
                .when()
                .delete("/user/{username}");
    }

    public Response login(String username, String password) {
        return RestAssured.given()
                .spec(requestSpecification)
                .queryParam("username", username)
                .queryParam("password", password)
                .when()
                .get("/user/login");
    }

    public Response logout() {
        return RestAssured.given()
                .spec(requestSpecification)
                .when()
                .get("/user/logout");
    }
}
