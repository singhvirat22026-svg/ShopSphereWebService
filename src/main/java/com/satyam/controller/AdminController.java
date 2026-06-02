package com.satyam.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.satyam.dto.ProductDto;
import com.satyam.entity.Product;
import com.satyam.service.AdminService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;





@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/api")
public class AdminController {

	private final AdminService adminService;
	@PostMapping("/saveProduct")
	public Boolean saveProduct(@ModelAttribute ProductDto productDto, @RequestPart MultipartFile img) {
		
		try {
			return adminService.saveProduct(productDto, img);
		}catch (Exception e) {
			return false;
		}
		
	}
	
	@GetMapping("/getAllProduct")
	public List<Product> getMethodName() {
		return adminService.getAllProduct();
	}
	
	@DeleteMapping("/delete/{id}")
	public boolean deleteProduct(@PathVariable String id) {
		
		return adminService.deleteProduct(id);
	}
	
	@PutMapping("/updateProduct")
	public Boolean updateProduct(@ModelAttribute ProductDto productDto, @RequestPart MultipartFile img) {
		System.out.println(productDto);
		try {
			return adminService.updateProduct(productDto,img);
		}catch (Exception e) {
			return false;
		}
		
		
	}
	
}
