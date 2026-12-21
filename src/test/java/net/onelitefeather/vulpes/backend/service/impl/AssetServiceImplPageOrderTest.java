package net.onelitefeather.vulpes.backend.service.impl;

import io.micronaut.data.model.Page;
import io.micronaut.data.model.Pageable;
import io.micronaut.data.model.Sort;
import net.onelitefeather.vulpes.backend.entity.asset.ProjectAssetRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Unit tests for the order of the asset pages")
class AssetServiceImplPageOrderTest {

    private Pageable requested;

    /** A repository that only answers the page lookups, with an empty page, and keeps the request */
    private ProjectAssetRepository recordingRepository() {
        return (ProjectAssetRepository) Proxy.newProxyInstance(
                getClass().getClassLoader(),
                new Class<?>[]{ProjectAssetRepository.class},
                (proxy, method, args) -> {
                    if (method.getName().startsWith("findByProjectId")) {
                        requested = (Pageable) args[args.length - 1];
                        return Page.empty();
                    }
                    throw new UnsupportedOperationException(method.getName());
                });
    }

    @Test
    @DisplayName("getAll() asks for the oldest asset first, so the pages don't overlap")
    void getAll_unsorted_ordersByCreation() {
        AssetServiceImpl service = new AssetServiceImpl(recordingRepository(), null, null, null, null);

        service.getAll(UUID.randomUUID(), null, Pageable.from(1, 200));

        assertEquals(1, requested.getNumber());
        assertEquals(
                List.of(Sort.Order.asc("creationDate"), Sort.Order.asc("id")),
                requested.getSort().getOrderBy()
        );
    }
}
