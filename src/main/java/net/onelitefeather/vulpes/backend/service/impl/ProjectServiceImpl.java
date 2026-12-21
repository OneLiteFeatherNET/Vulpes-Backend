package net.onelitefeather.vulpes.backend.service.impl;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import io.micronaut.data.model.Page;
import io.micronaut.data.model.Pageable;
import net.onelitefeather.vulpes.api.model.pack.PackMetaEntity;
import net.onelitefeather.vulpes.api.model.pack.PackType;
import net.onelitefeather.vulpes.api.model.project.ProjectEntity;
import net.onelitefeather.vulpes.api.repository.ProjectRepository;
import net.onelitefeather.vulpes.backend.domain.project.ProjectModelDTO;
import net.onelitefeather.vulpes.backend.domain.project.ProjectModelResponseDTO;
import net.onelitefeather.vulpes.backend.entity.pack.PackIconRepository;
import net.onelitefeather.vulpes.backend.exception.ApiException;
import net.onelitefeather.vulpes.backend.service.ProjectService;
import net.onelitefeather.vulpes.backend.service.StablePageOrder;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Implementation of the {@link ProjectService} interface.
 */
@Singleton
public class ProjectServiceImpl
        extends AbstractCrudService<ProjectEntity, UUID, ProjectModelDTO, ProjectModelResponseDTO.ProjectModelDTO>
        implements ProjectService {

    private final ProjectRepository projectRepository;
    private final PackIconRepository packIconRepository;

    @Inject
    public ProjectServiceImpl(ProjectRepository projectRepository, PackIconRepository packIconRepository) {
        super(
                projectRepository,
                ProjectModelDTO::toProjectEntity,
                project -> describe(packIconRepository, project),
                ProjectModelDTO::id,
                "Project"
        );
        this.projectRepository = projectRepository;
        this.packIconRepository = packIconRepository;
    }

    /**
     * {@inheritDoc}
     *
     * <p>The pack icons of the whole page are read with one query rather than one per project.
     */
    @Override
    public Page<ProjectModelResponseDTO.ProjectModelDTO> getAll(Pageable pageable) {
        Page<ProjectEntity> page = projectRepository.findAll(StablePageOrder.of(pageable));
        Map<UUID, UUID> icons = packIcons(
                packIconRepository,
                page.getContent().stream().map(ProjectEntity::getId).toList()
        );
        return page.map(project ->
                ProjectModelResponseDTO.ProjectModelDTO.createDTO(project, icons.get(project.getId())));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ProjectModelResponseDTO.ProjectModelDTO describe(ProjectEntity project) {
        return describe(packIconRepository, project);
    }

    private static ProjectModelResponseDTO.ProjectModelDTO describe(
            PackIconRepository packIconRepository,
            ProjectEntity project
    ) {
        UUID icon = packIcons(packIconRepository, List.of(project.getId())).get(project.getId());
        return ProjectModelResponseDTO.ProjectModelDTO.createDTO(project, icon);
    }

    /**
     * The icon asset of the resource pack of each of the projects that has one, by project.
     */
    private static Map<UUID, UUID> packIcons(PackIconRepository packIconRepository, Collection<UUID> projectIds) {
        if (projectIds.isEmpty()) {
            return Map.of();
        }
        return packIconRepository.findWithIconByProjects(PackType.RESOURCE, projectIds).stream()
                .collect(Collectors.toMap(
                        (PackMetaEntity pack) -> pack.getProject().getId(),
                        (PackMetaEntity pack) -> pack.getIconAsset().getId()
                ));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<ProjectEntity> findProjectByKey(String key) {
        return projectRepository.findByKey(key);
    }

    /**
     * {@inheritDoc}
     *
     * @throws ApiException {@code RESOURCE_CONFLICT} if a project with the requested key already exists
     */
    @Override
    public ProjectModelResponseDTO.ProjectModelDTO create(ProjectModelDTO dto) {
        requireKeyAvailable(dto.key());
        return super.create(dto);
    }

    /**
     * Rejects a key that is already taken by another project.
     *
     * @param key the key to check
     * @throws ApiException {@code RESOURCE_CONFLICT} if a project with that key already exists
     */
    private void requireKeyAvailable(String key) {
        if (findProjectByKey(key).isPresent()) {
            throw ApiException.conflict("A project with key '" + key + "' already exists.");
        }
    }
}


