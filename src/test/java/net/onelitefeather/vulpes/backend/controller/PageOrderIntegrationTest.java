package net.onelitefeather.vulpes.backend.controller;

import io.micronaut.runtime.server.EmbeddedServer;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import jakarta.inject.Inject;
import net.onelitefeather.vulpes.backend.domain.attribute.AttributeModelDTO;
import net.onelitefeather.vulpes.backend.domain.attribute.AttributeModelResponseDTO;
import net.onelitefeather.vulpes.backend.domain.project.ProjectModelDTO;
import net.onelitefeather.vulpes.backend.domain.project.ProjectModelResponseDTO;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.testcontainers.junit.jupiter.EnabledIfDockerAvailable;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;

@MicronautTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@DisplayName("Integration tests for the order of the pages of a model list")
@EnabledIfDockerAvailable
class PageOrderIntegrationTest {

    @Inject
    EmbeddedServer server;

    @BeforeAll
    void setUp() {
        RestAssured.baseURI = server.getURL().toString();
    }

    @Test
    @DisplayName("the pages keep the order of creation after a model was saved again")
    void pages_keepCreationOrder_afterUpdate() {
        String path = attributePath();
        AttributeModelResponseDTO.AttributeModelDTO first = create(path, "Alpha", "alpha");
        create(path, "Beta", "beta");
        create(path, "Gamma", "gamma");
        // A new key changes an indexed column, so PostgreSQL writes the new version of the row
        // behind the others instead of in its old place
        given()
                .contentType(ContentType.JSON)
                .body(new AttributeModelDTO(first.id(), "Alpha 2", "alpha-2", 2.0, 0.0, 20.0, false, null, null))
                .post(path + "/update")
                .then().statusCode(200);

        assertEquals(List.of("alpha-2", "beta", "gamma"), keysPageByPage(path, ""));
    }

    @Test
    @DisplayName("the pages follow a requested sort")
    void pages_followRequestedSort() {
        String path = attributePath();
        create(path, "Beta", "beta");
        create(path, "Gamma", "gamma");
        create(path, "Alpha", "alpha");

        assertEquals(List.of("gamma", "beta", "alpha"), keysPageByPage(path, "&sort=key,desc"));
    }

    @ParameterizedTest(name = "{0}")
    @ValueSource(strings = {
            "attribute", "blockstate", "advancement", "item", "font", "sound",
            "dimension", "expression", "expression-function"
    })
    @DisplayName("every model list can be read in the default order")
    void modelList_readsInDefaultOrder(String model) {
        String path = attributePath().replace("/attribute", "/" + model);

        given().get(path + "/?size=1").then().statusCode(200);
    }

    @Test
    @DisplayName("the project list can be read in the default order")
    void projectList_readsInDefaultOrder() {
        given().get("/project/?size=1").then().statusCode(200);
    }

    private String attributePath() {
        ProjectModelResponseDTO.ProjectModelDTO project = given()
                .contentType(ContentType.JSON)
                .body(new ProjectModelDTO(null, "Page order", "page-order-" + UUID.randomUUID(), null, null, null, false))
                .post("/project")
                .then().statusCode(200)
                .extract().as(ProjectModelResponseDTO.ProjectModelDTO.class);
        return "/project/" + project.id() + "/attribute";
    }

    private AttributeModelResponseDTO.AttributeModelDTO create(String path, String name, String key) {
        return given()
                .contentType(ContentType.JSON)
                .body(new AttributeModelDTO(null, name, key, 1.0, 0.0, 10.0, false, null, null))
                .post(path)
                .then().statusCode(200)
                .extract().as(AttributeModelResponseDTO.AttributeModelDTO.class);
    }

    /** The keys of the list, read one model per page as a client scrolling through it would */
    private List<String> keysPageByPage(String path, String query) {
        List<String> keys = new ArrayList<>();
        for (int page = 0; page < 3; page++) {
            keys.add(given()
                    .get(path + "/?size=1&page=" + page + query)
                    .then().statusCode(200)
                    .extract().jsonPath().getString("content[0].key"));
        }
        return keys;
    }
}
