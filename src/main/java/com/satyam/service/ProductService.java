package com.satyam.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.satyam.dto.ProductDto;
import com.satyam.entity.Product;
import com.satyam.repo.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

	private final ProductRepository productRepository;

	public Product getProduct(String id) {
		
		return productRepository.findById(id).orElse(null);
	}

	public List<ProductDto> searchProduct(String productName) {
	  List<Product> products=productRepository.findByNameContainingIgnoreCase(productName);
	  
		return products.stream()
				.map(product-> ProductDto.builder()
						.name(product.getName())
						.id(product.getId())
						.description(product.getDescription())
						.price(product.getPrice())
						.stock(product.getStock())
						.imageUrl(product.getImageUrl())
						.build())
				.toList();
				
	}
	
	
	
	
	
}
