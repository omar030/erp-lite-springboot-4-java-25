package com.course.springboot.erplite.persistence.jpa.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.course.springboot.erplite.persistence.jpa.entities.ProductEntity;

public interface ProductRepository extends JpaRepository<ProductEntity, UUID> {
}
