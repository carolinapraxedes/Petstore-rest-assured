package io.petstore.test;

import io.petstore.client.PetClient;
import io.petstore.config.BaseApiTest;
import io.petstore.factory.TestDataFactory;
import io.petstore.model.Pet;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.notNullValue;

class PetApiTest extends BaseApiTest {

    private PetClient petClient;

    @BeforeEach
    void setUp() {
        petClient = new PetClient(requestSpec());
    }

    @Test
    void shouldCreatePetSuccessfully() {
        Pet pet = TestDataFactory.newPet();

        petClient.createPet(pet)
                .then()
                .statusCode(200)
                .body("id", equalTo(pet.getId()))
                .body("name", equalTo(pet.getName()))
                .body("status", equalTo(pet.getStatus()));
    }

    @Test
    void shouldGetCreatedPetAndValidateName() {
        Pet pet = TestDataFactory.newPet();
        petClient.createPet(pet).then().statusCode(200);

        petClient.getPetById(pet.getId())
                .then()
                .statusCode(200)
                .body("name", equalTo(pet.getName()));
    }

    @Test
    void shouldUpdatePetSuccessfully() {
        Pet pet = TestDataFactory.newPet();
        petClient.createPet(pet).then().statusCode(200);

        pet.setName("updated-" + pet.getName());
        pet.setStatus("pending");

        petClient.updatePet(pet)
                .then()
                .statusCode(200)
                .body("name", equalTo(pet.getName()))
                .body("status", equalTo(pet.getStatus()));
    }

    @Test
    void shouldFindPetsByStatus() {
        Pet pet = TestDataFactory.newPet();
        petClient.createPet(pet).then().statusCode(200);

        petClient.findPetsByStatus(List.of(pet.getStatus()))
                .then()
                .statusCode(200)
                .body("status", hasItem(pet.getStatus()));
    }

    @Test
    void shouldFindPetsByTags() {
        Pet pet = TestDataFactory.newPet();
        petClient.createPet(pet).then().statusCode(200);

        petClient.findPetsByTags(List.of(pet.getTags().get(0).getName()))
                .then()
                .statusCode(200)
                .body("name", hasItem(pet.getName()));
    }

    @Test
    void shouldUpdatePetWithFormSuccessfully() {
        Pet pet = TestDataFactory.newPet();
        petClient.createPet(pet).then().statusCode(200);

        String updatedName = "form-" + pet.getName();
        String updatedStatus = "sold";

        petClient.updatePetWithForm(pet.getId(), updatedName, updatedStatus)
                .then()
                .statusCode(200);

        petClient.getPetById(pet.getId())
                .then()
                .statusCode(200)
                .body("name", equalTo(updatedName))
                .body("status", equalTo(updatedStatus));
    }

    @Test
    void shouldUploadPetImageSuccessfully() throws IOException {
        Pet pet = TestDataFactory.newPet();
        petClient.createPet(pet).then().statusCode(200);

        Path tempFile = Files.createTempFile("pet-image-", ".txt");
        Files.writeString(tempFile, "pet image content");

        try {
            petClient.uploadImage(pet.getId(), "profile image", tempFile.toFile())
                    .then()
                    .statusCode(200)
                    .body("message", notNullValue());
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }

    @Test
    void shouldDeletePetSuccessfully() {
        Pet pet = TestDataFactory.newPet();
        petClient.createPet(pet).then().statusCode(200);

        petClient.deletePet(pet.getId())
                .then()
                .statusCode(200);

        petClient.getPetById(pet.getId())
                .then()
                .statusCode(404);
    }
}
