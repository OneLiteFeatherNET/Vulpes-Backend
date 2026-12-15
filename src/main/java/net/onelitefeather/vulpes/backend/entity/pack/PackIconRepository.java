package net.onelitefeather.vulpes.backend.entity.pack;

import io.micronaut.data.annotation.Query;
import io.micronaut.data.annotation.Repository;
import io.micronaut.data.repository.GenericRepository;
import net.onelitefeather.vulpes.api.model.pack.PackMetaEntity;
import net.onelitefeather.vulpes.api.model.pack.PackType;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

/**
 * Reads the icon assets of the packs of several projects at once, for the project list.
 */
@Repository
public interface PackIconRepository extends GenericRepository<PackMetaEntity, UUID> {

    /**
     * Returns the pack metadata of the given type that names an icon, for each of the given projects that has
     * one, with the icon asset loaded.
     *
     * @param packType   the type of the packs
     * @param projectIds the projects of the packs
     * @return the pack metadata with an icon, at most one per project
     */
    @Query("SELECT p FROM PackMetaEntity p JOIN FETCH p.iconAsset "
            + "WHERE p.packType = :packType AND p.project.id IN (:projectIds)")
    List<PackMetaEntity> findWithIconByProjects(PackType packType, Collection<UUID> projectIds);
}
