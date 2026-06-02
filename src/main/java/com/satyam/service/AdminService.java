package com.satyam.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.satyam.dto.ProductDto;
import com.satyam.entity.Product;
import com.satyam.repo.AdminProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminService {
	private final AdminProductRepository adminProductRepository;
	
	public Boolean saveProduct(ProductDto addProductDTO, MultipartFile img) throws IOException {

	    Product product = adminProductRepository
	            .findByName(addProductDTO.getName())
	            .orElse(null);

	    if(product == null) {

	        String uploadDir = "src/main/resources/static/images/products/";
	        String fileName = img.getOriginalFilename();

	        Path path = Paths.get(uploadDir, fileName);
	        Files.write(path, img.getBytes());

	        Product p = new Product();
	        p.setName(addProductDTO.getName());
	        p.setPrice(addProductDTO.getPrice());
	        p.setDescription(addProductDTO.getDescription());
	        p.setStock(addProductDTO.getStock());
	        System.out.println(addProductDTO.getStock());
	        p.setImageUrl("http://localhost:1998/images/products/" + fileName);

	        adminProductRepository.save(p);

	        return true;
	    }

	    return false;
	}

	public List<Product> getAllProduct() {
		
		return adminProductRepository.findAll();
	}

	public boolean deleteProduct(String id) {
		Product product=adminProductRepository.findById(id).orElse(null);
		if(product!=null) {
			adminProductRepository.delete(product);
			return true;
		}
		return false;
	}

	public Boolean updateProduct(ProductDto productDto, MultipartFile img) {
		Product product=adminProductRepository.findById(productDto.getId()).orElse(null);
		if(product!=null) {
			if(img != null && !img.isEmpty()) {
				  String uploadDir = "src/main/resources/static/images/products/";
			        String fileName = img.getOriginalFilename();

			        Path path = Paths.get(uploadDir, fileName);
			        try {
						Files.write(path, img.getBytes());
					} catch (IOException e) {
						
						e.printStackTrace();
						return false;
					}
			        product.setImageUrl("http://localhost:1998/images/products/" + fileName);
			}
			product.setName(productDto.getName());
			product.setDescription(productDto.getDescription());
			product.setPrice(productDto.getPrice());
			product.setStock(productDto.getStock());
			
			adminProductRepository.save(product);
			return true;
		}
		return false;
	}

}
