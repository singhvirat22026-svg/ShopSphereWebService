package com.satyam.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.satyam.dto.ProductDto;
import com.satyam.entity.Product;
import com.satyam.service.ProductService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequiredArgsConstructor
@RequestMapping("/product/api")
public class ProductController {
	
	private final ProductService productService;
	
	@GetMapping("/getProduct/{id}")
	public Product getProduct(@PathVariable String id) {
		
		
		return productService.getProduct(id) ;
	}
	
	@GetMapping("/searchProduct/{productName}")
	public List<ProductDto> searchProduct(@PathVariable String productName) {
		return productService.searchProduct(productName);
	}
	

}
