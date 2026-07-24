package com.course.springboot.erplite.persistence.mongo.repositories;

import com.course.springboot.erplite.persistence.mongo.documents.CatalogDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CatalogRepository extends MongoRepository<CatalogDocument, String> {
}
