package com.course.springboot.erplite.persistence.mongo.embedded;

import java.math.BigDecimal;
import java.util.List;

public record CatalogItemMetadata(
        String icon,

        String color,

        BigDecimal fee,

        List<String> nextStatuses
) {
}
