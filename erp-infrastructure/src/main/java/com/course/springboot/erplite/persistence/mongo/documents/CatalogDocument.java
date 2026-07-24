package com.course.springboot.erplite.persistence.mongo.documents;

import com.course.springboot.erplite.persistence.mongo.embedded.CatalogItem;
import com.course.springboot.erplite.persistence.mongo.enums.CatalogType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "catalogs")
public class CatalogDocument {

    @Id
    private String id;

    private String name;

    private String description;

    private boolean active;

    private CatalogType catalogType;

    private List<CatalogItem> items;

    private Instant createdAt;

    private Instant updatedAt;
}
