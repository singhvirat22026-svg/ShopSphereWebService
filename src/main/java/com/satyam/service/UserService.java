package com.satyam.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.satyam.dto.LoginDTO;
import com.satyam.dto.OrderDto;
import com.satyam.dto.UserDto;
import com.satyam.entity.Order;
import com.satyam.entity.Product;
import com.satyam.entity.User;
import com.satyam.repo.AuthRepository;
import com.satyam.repo.OrderRepository;
import com.satyam.repo.UserProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

	private  final UserProductRepository userProductRepository;
	private final OrderRepository orderRepository;
	private final AuthRepository authRepository;
	public List<Product> getAllProduct() {
		
		return userProductRepository.findAll();
	}
	public List<Order> getAllOrder(OrderDto orderDto) {
		
		List<Order> orders= orderRepository.findAllByUserEmail(orderDto.getUserEmail());
		if(  orders.size()!=0 && !orders.isEmpty()) {
			for(Order order: orders) {
				LocalDateTime now=LocalDateTime.now();
				if(now.isAfter(order.getDeliveredDate())|| order.getOrderDateTime().equals(order.getDeliveredDate())) {
					order.setStatus("DELIVERED");
					orderRepository.save(order);
				}
			}
		}
		
		return orders;
	}
	public LoginDTO getUser(String userEmail) {
		
		User user=authRepository.findById(userEmail).orElse(null);
		LoginDTO loginDTO =LoginDTO.builder()
				.name(user.getName())
				.email(userEmail)
				.role(user.getRole())
				.build();
		
		return loginDTO ;
	}
	public List<UserDto> getAllUser() {

	    List<User> users = authRepository.findAll();

	  
	    
	    return users.stream()
	            .map(user -> UserDto.builder()
	            	
	                    .name(user.getName())
	                    .email(user.getEmail())
	                    .phone(user.getPhone())
	                    .age(user.getAge())
	                    .role(user.getRole())
	                    .status(user.getStatus())
	                    .creationTime(user.getCreationTime())
	                    .lastLogin(user.getLastLogin())
	                    .build())
	            .toList();
	    
	  
	}
	public Boolean toggleStatus(String userId) {
		System.out.println(userId);
		User user=authRepository.findById(userId).orElse(null);
//		System.out.println(user.getStatus());
		if(user==null)return false;
		else {
			if(user.getStatus().equals("ACTIVE")) {
				user.setStatus("BLOCKED");
			}else {
				user.setStatus("ACTIVE");
			}
			authRepository.save(user);
			return true;
		}
		
	}

	
	
}
