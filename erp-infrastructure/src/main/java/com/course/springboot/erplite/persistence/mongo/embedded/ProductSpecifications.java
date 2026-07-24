package com.course.springboot.erplite.persistence.mongo.embedded;

public record ProductSpecifications(
        String processor,

        String ram,

        String storage,

        String display,

        String weight
) {
}
