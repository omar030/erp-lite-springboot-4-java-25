package com.course.springboot.erplite;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.course.springboot.erplite.persistence.mongo.repositories.CatalogRepository;

@SpringBootApplication
public class ErpLiteApplication implements CommandLineRunner {

    //MongoDB
    private final CatalogRepository catalogRepository;
    
    //JPA
    //private final ProductRepository productRespository;
    
    public static void main(String[] args) {
        SpringApplication.run(ErpLiteApplication.class, args);
    }

    //MongoDB
     public ErpLiteApplication(CatalogRepository catalogRepository) {
        this.catalogRepository = catalogRepository;
    }
   
    //MongoDB
    @Override
    public void run(String... args) throws Exception {
        this.catalogRepository.findAll().stream()
            .map( catalog -> catalog.getName())
            .forEach(System.out::println);
    }    
        
    /* //JPA
    public ErpLiteApplication(ProductRepository productRespository) {
        this.productRespository = productRespository;
    }
    
    //JPA
    @Override
    public void run(String... args) throws Exception {
        this.productRespository.findAll().stream()
            .map(ProductEntity::getName)
            .forEach(System.out::println);
    } */
}