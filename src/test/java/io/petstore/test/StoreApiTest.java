package io.petstore.test;

import io.petstore.client.PetClient;
import io.petstore.client.StoreClient;
import io.petstore.config.BaseApiTest;
import io.petstore.factory.TestDataFactory;
import io.petstore.model.Order;
import io.petstore.model.Pet;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

class StoreApiTest extends BaseApiTest {

    private StoreClient storeClient;
    private PetClient petClient;

    @BeforeEach
    void setUp() {
        storeClient = new StoreClient(requestSpec());
        petClient = new PetClient(requestSpec());
    }

    @Test
    void shouldGetInventorySuccessfully() {
        storeClient.getInventory()
                .then()
                .statusCode(200)
                .body("$", notNullValue());
    }

    @Test
    void shouldPlaceGetAndDeleteOrderSuccessfully() {
        Pet pet = TestDataFactory.newPet();
        petClient.createPet(pet).then().statusCode(200);

        Order order = TestDataFactory.newOrder(pet.getId());

        storeClient.placeOrder(order)
                .then()
                .statusCode(200)
                .body("id", equalTo(order.getId()))
                .body("petId", equalTo(order.getPetId()))
                .body("status", equalTo(order.getStatus()));

        storeClient.getOrderById(order.getId())
                .then()
                .statusCode(200)
                .body("id", equalTo(order.getId()));

        storeClient.deleteOrder(order.getId())
                .then()
                .statusCode(200);
    }
}
