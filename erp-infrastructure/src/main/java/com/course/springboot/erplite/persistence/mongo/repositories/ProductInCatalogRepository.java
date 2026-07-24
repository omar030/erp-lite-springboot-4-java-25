package com.course.springboot.erplite.persistence.mongo.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.course.springboot.erplite.persistence.mongo.documents.ProductDocument;

public interface ProductInCatalogRepository extends MongoRepository<ProductDocument, String> {
}
