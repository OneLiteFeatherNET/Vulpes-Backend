package net.onelitefeather.vulpes.backend.service;

import io.micronaut.data.model.Pageable;
import io.micronaut.data.model.Sort;

import java.util.ArrayList;
import java.util.List;

/**
 * Gives a page request an order that is the same for every page.
 *
 * <p>Each page is its own query with an offset. Without an order that tells every row apart,
 * PostgreSQL may return the rows of two queries in a different order, for example after a row was
 * updated, so a page repeats rows of the one before or skips some
 */
public final class StablePageOrder {

    private static final Sort.Order BY_CREATION = Sort.Order.asc("creationDate");
    private static final Sort.Order BY_ID = Sort.Order.asc("id");

    private StablePageOrder() {
    }

    /**
     * Returns {@code pageable} ordered the way it asks for, the oldest first when it asks for no
     * order, and by id last to tell rows with the same values apart
     *
     * @param pageable the requested page
     * @return the same page in a stable order
     */
    public static Pageable of(Pageable pageable) {
        List<Sort.Order> orders = new ArrayList<>(pageable.getSort().getOrderBy());
        if (orders.isEmpty()) {
            orders.add(BY_CREATION);
        }
        if (orders.stream().noneMatch(order -> order.getProperty().equals(BY_ID.getProperty()))) {
            orders.add(BY_ID);
        }
        return pageable.withSort(Sort.of(orders));
    }
}
