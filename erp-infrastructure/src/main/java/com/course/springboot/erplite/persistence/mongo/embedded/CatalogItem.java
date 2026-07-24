package com.course.springboot.erplite.persistence.mongo.embedded;

public record CatalogItem(
        String id,

        String code,

        String value,

        String description,

        Integer displayOrder,

        CatalogItemMetadata metadata
) {

}
