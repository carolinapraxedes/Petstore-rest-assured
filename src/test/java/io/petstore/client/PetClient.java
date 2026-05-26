package io.petstore.client;

import io.petstore.model.Pet;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.io.File;
import java.util.List;

public class PetClient {

    private final RequestSpecification requestSpecification;

    public PetClient(RequestSpecification requestSpecification) {
        this.requestSpecification = requestSpecification;
    }

    public Response createPet(Pet pet) {
        return RestAssured.given()
                .spec(requestSpecification)
                .body(pet)
                .when()
                .post("/pet");
    }

    public Response updatePet(Pet pet) {
        return RestAssured.given()
                .spec(requestSpecification)
                .body(pet)
                .when()
                .put("/pet");
    }

    public Response findPetsByStatus(List<String> statuses) {
        return RestAssured.given()
                .spec(requestSpecification)
                .queryParam("status", statuses.toArray())
                .when()
                .get("/pet/findByStatus");
    }

    public Response findPetsByTags(List<String> tags) {
        return RestAssured.given()
                .spec(requestSpecification)
                .queryParam("tags", tags.toArray())
                .when()
                .get("/pet/findByTags");
    }

    public Response getPetById(Long petId) {
        return RestAssured.given()
                .spec(requestSpecification)
                .pathParam("petId", petId)
                .when()
                .get("/pet/{petId}");
    }

    public Response updatePetWithForm(Long petId, String name, String status) {
        return RestAssured.given()
                .spec(requestSpecification)
                .contentType("application/x-www-form-urlencoded")
                .formParam("name", name)
                .formParam("status", status)
                .pathParam("petId", petId)
                .when()
                .post("/pet/{petId}");
    }

    public Response deletePet(Long petId) {
        return RestAssured.given()
                .spec(requestSpecification)
                .header("api_key", "special-key")
                .pathParam("petId", petId)
                .when()
                .delete("/pet/{petId}");
    }

    public Response uploadImage(Long petId, String metadata, File file) {
        return RestAssured.given()
                .spec(requestSpecification)
                .contentType("multipart/form-data")
                .multiPart("additionalMetadata", metadata)
                .multiPart("file", file)
                .pathParam("petId", petId)
                .when()
                .post("/pet/{petId}/uploadImage");
    }
}
