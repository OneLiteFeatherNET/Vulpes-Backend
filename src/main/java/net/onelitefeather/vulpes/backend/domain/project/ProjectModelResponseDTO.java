package net.onelitefeather.vulpes.backend.domain.project;

import io.micronaut.serde.annotation.Serdeable;
import io.swagger.v3.oas.annotations.media.Schema;
import net.onelitefeather.vulpes.api.model.project.ProjectEntity;

import java.util.UUID;

@Schema(description = "Response DTO for Project Model")
@Serdeable
public interface ProjectModelResponseDTO {

    /**
     * The {@link ProjectModelDTO} is used to represent a project model in the system.
     *
     * @param id          the unique identifier of the project model
     * @param displayName the display name of the project
     * @param key         the unique key of the project
     * @param projectUrl  the project URL
     * @param docuUrl     the documentation URL
     * @param description the description of the project
     * @param labor           whether the project is a labor project
     * @param packIconAssetId the texture asset used as the icon of the resource pack, {@code null} for none
     */
    @Schema(
            name = "ResponseProjectModelDTO",
            description = "Project Model Data"
    )
    @Serdeable
    record ProjectModelDTO(
            @Schema(description = "UUID of the Project Model") UUID id,
            @Schema(description = "Display name of the project") String displayName,
            @Schema(description = "Unique key of the project") String key,
            @Schema(description = "Project URL") String projectUrl,
            @Schema(description = "Documentation URL") String docuUrl,
            @Schema(description = "Description of the project") String description,
            @Schema(description = "Labor status of the project") boolean labor,
            @Schema(description = "ID of the texture asset used as the icon of the resource pack, null for none. "
                    + "Lets the project list show the icon without reading the pack meta of each project.",
                    nullable = true)
            UUID packIconAssetId
    ) implements ProjectModelResponseDTO {

        /**
         * Creates a DTO from a ProjectEntity.
         *
         * @param model           the ProjectEntity to convert
         * @param packIconAssetId the icon asset of the project's resource pack, {@code null} for none
         * @return a new ProjectModelDTO instance
         */
        public static ProjectModelDTO createDTO(ProjectEntity model, UUID packIconAssetId) {
            return new ProjectModelDTO(
                    model.getId(),
                    model.getDisplayName(),
                    model.getKey(),
                    model.getProjectUrl(),
                    model.getDocuUrl(),
                    model.getDescription(),
                    model.isLabor(),
                    packIconAssetId
            );
        }
    }
}
