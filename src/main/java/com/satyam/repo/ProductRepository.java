package com.satyam.repo;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.satyam.entity.Product;

public interface ProductRepository extends MongoRepository<Product, String> {

	List<Product> findByNameContainingIgnoreCase(String productName);

}
