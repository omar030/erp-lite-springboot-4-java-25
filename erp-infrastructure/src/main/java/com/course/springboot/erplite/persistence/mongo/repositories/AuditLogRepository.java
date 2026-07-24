package com.course.springboot.erplite.persistence.mongo.repositories;

import org.bson.types.ObjectId;

import com.course.springboot.erplite.persistence.mongo.documents.AuditLogDocument;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface AuditLogRepository extends MongoRepository<AuditLogDocument, ObjectId> {
}
