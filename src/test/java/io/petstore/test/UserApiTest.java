package io.petstore.test;

import io.petstore.client.UserClient;
import io.petstore.config.BaseApiTest;
import io.petstore.factory.TestDataFactory;
import io.petstore.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

class                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            UserApiTest extends BaseApiTest {

    private UserClient userClient;

    @BeforeEach
    void setUp() {
        userClient = new UserClient(requestSpec());
    }

    @Test
    void shouldCreateAndGetUserSuccessfully() {
        User user = TestDataFactory.newUser();

        userClient.createUser(user)
                .then()
                .statusCode(200);

        userClient.getUserByUsername(user.getUsername())
                .then()
                .statusCode(200)
                .body("username", equalTo(user.getUsername()))
                .body("email", equalTo(user.getEmail()));
    }

    @Test
    void shouldUpdateUserSuccessfully() {
        User user = TestDataFactory.newUser();
        userClient.createUser(user).then().statusCode(200);

        user.setFirstName("Updated");
        user.setLastName("User");

        userClient.updateUser(user.getUsername(), user)
                .then()
                .statusCode(200);

        userClient.getUserByUsername(user.getUsername())
                .then()
                .statusCode(200)
                .body("firstName", equalTo(user.getFirstName()))
                .body("lastName", equalTo(user.getLastName()));
    }

    @Test
    void shouldLoginAndLogoutSuccessfully() {
        User user = TestDataFactory.newUser();
        userClient.createUser(user).then().statusCode(200);

        userClient.login(user.getUsername(), user.getPassword())
                .then()
                .statusCode(200)
                .body(containsString("logged in user session"));

        userClient.logout()
                .then()
                .statusCode(200);
    }

    @Test
    void shouldCreateUsersWithArraySuccessfully() {
        List<User> users = List.of(TestDataFactory.newUser(), TestDataFactory.newUser());

        userClient.createUsersWithArray(users)
                .then()
                .statusCode(200)
                .body("message", notNullValue());
    }

    @Test
    void shouldCreateUsersWithListSuccessfully() {
        List<User> users = List.of(TestDataFactory.newUser(), TestDataFactory.newUser());

        userClient.createUsersWithList(users)
                .then()
                .statusCode(200)
                .body("message", notNullValue());
    }

    @Test
    void shouldDeleteUserSuccessfully() {
        User user = TestDataFactory.newUser();
        userClient.createUser(user).then().statusCode(200);

        userClient.deleteUser(user.getUsername())
                .then()
                .statusCode(200);

        userClient.getUserByUsername(user.getUsername())
                .then()
                .statusCode(404);
    }
}
