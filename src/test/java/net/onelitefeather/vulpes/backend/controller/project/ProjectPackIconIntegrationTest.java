package net.onelitefeather.vulpes.backend.controller.project;

import io.micronaut.runtime.server.EmbeddedServer;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import jakarta.inject.Inject;
import net.onelitefeather.vulpes.api.model.asset.AssetKeySpace;
import net.onelitefeather.vulpes.api.model.asset.AssetKind;
import net.onelitefeather.vulpes.api.model.asset.ProjectAssetEntity;
import net.onelitefeather.vulpes.api.model.pack.PackType;
import net.onelitefeather.vulpes.api.repository.ProjectRepository;
import net.onelitefeather.vulpes.backend.domain.pack.PackMetaDTO;
import net.onelitefeather.vulpes.backend.domain.project.ProjectModelDTO;
import net.onelitefeather.vulpes.backend.domain.project.ProjectModelResponseDTO;
import net.onelitefeather.vulpes.backend.entity.asset.ProjectAssetRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.testcontainers.junit.jupiter.EnabledIfDockerAvailable;

import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.fail;

@MicronautTest(transactional = false)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@DisplayName("Integration tests for the pack icon in the project responses")
@EnabledIfDockerAvailable
class ProjectPackIconIntegrationTest {

    @Inject
    EmbeddedServer server;

    @Inject
    ProjectRepository projectRepository;

    @Inject
    ProjectAssetRepository assetRepository;

    @BeforeEach
    void setup() {
        RestAssured.baseURI = server.getURL().toString();
    }

    private UUID createProject() {
        return given()
                .contentType(ContentType.JSON)
                .body(new ProjectModelDTO(null, "Icons", "icons-" + UUID.randomUUID(), null, null, null, false))
                .post("/project")
                .then().statusCode(200)
                .extract().as(ProjectModelResponseDTO.ProjectModelDTO.class)
                .id();
    }

    private UUID createTexture(UUID project) {
        ProjectAssetEntity asset = new ProjectAssetEntity();
        asset.setProject(projectRepository.findById(project).orElseThrow());
        asset.setKey("vulpes:pack/icon-" + UUID.randomUUID().toString().substring(0, 8));
        asset.setDisplayName("Icon");
        asset.setKind(AssetKind.TEXTURE);
        asset.setKeySpace(AssetKeySpace.of(AssetKind.TEXTURE));
        asset.setFileName("pack.png");
        asset.setContentType(AssetKind.TEXTURE.contentType());
        asset.setSize(1);
        asset.setSha1("0".repeat(40));
        return assetRepository.save(asset).getId();
    }

    private void putPackMeta(UUID project, PackType type, UUID iconAssetId) {
        given().contentType(ContentType.JSON)
                .body(new PackMetaDTO("{\"text\":\"My pack\"}", 48, 0, 57, null, null, iconAssetId))
                .put("/project/" + project + "/pack-meta/" + type)
                .then().statusCode(200);
    }

    /**
     * The pack icon of {@code project} as the project list answers it. Walks the pages, since the other tests
     * create more projects than one page holds.
     */
    private String iconInList(UUID project) {
        String match = "content.find { it.id == '" + project + "' }";
        for (int page = 0; ; page++) {
            JsonPath list = given().get("/project?size=100&page=" + page)
                    .then().statusCode(200)
                    .extract().jsonPath();
            if (list.get(match) != null) {
                return list.getString(match + ".packIconAssetId");
            }
            if (list.getList("content").isEmpty()) {
                return fail("project " + project + " is not in the list");
            }
        }
    }

    private String iconById(UUID project) {
        return given().get("/project/" + project)
                .then().statusCode(200)
                .extract().jsonPath()
                .getString("packIconAssetId");
    }

    @Test
    @DisplayName("the list and a single project name the icon of the resource pack")
    void namesTheResourcePackIcon() {
        UUID project = createProject();
        UUID icon = createTexture(project);
        putPackMeta(project, PackType.RESOURCE, icon);

        assertEquals(icon.toString(), iconInList(project));
        assertEquals(icon.toString(), iconById(project));
    }

    @Test
    @DisplayName("a project without a pack has no icon")
    void noPackNoIcon() {
        UUID project = createProject();

        assertNull(iconInList(project));
        assertNull(iconById(project));
    }

    @Test
    @DisplayName("the icon of the data pack does not count")
    void dataPackIconIsIgnored() {
        UUID project = createProject();
        putPackMeta(project, PackType.DATA, createTexture(project));

        assertNull(iconInList(project));
    }

    @Test
    @DisplayName("removing the icon from the resource pack removes it from the project")
    void removedIconIsGone() {
        UUID project = createProject();
        putPackMeta(project, PackType.RESOURCE, createTexture(project));

        putPackMeta(project, PackType.RESOURCE, null);

        assertNull(iconInList(project));
    }
}
