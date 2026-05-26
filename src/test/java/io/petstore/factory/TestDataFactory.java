package io.petstore.factory;

import io.petstore.model.Order;
import io.petstore.model.Pet;
import io.petstore.model.Tag;
import io.petstore.model.User;

import java.time.Instant;
import java.util.List;

public final class TestDataFactory {

    private TestDataFactory() {
    }

    public static Pet newPet() {
        long suffix = System.currentTimeMillis();
        return new Pet(
                suffix,
                "pet-" + suffix,
                List.of("https://example.com/pets/" + suffix + ".jpg"),
                List.of(new Tag(suffix, "tag-" + suffix)),
                "available"
        );
    }

    public static Order newOrder(Long petId) {
        long suffix = System.currentTimeMillis();
        return new Order(
                suffix,
                petId,
                1,
                Instant.now().toString(),
                "placed",
                true
        );
    }

    public static User newUser() {
        long suffix = System.currentTimeMillis();
        return new User(
                suffix,
                "user_" + suffix,
                "Codex",
                "Tester",
                "user_" + suffix + "@mail.com",
                "pwd123",
                "11999999999",
                1
        );
    }
}
