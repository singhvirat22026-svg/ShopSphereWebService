package com.satyam.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.satyam.controller.OrderController;
import com.satyam.dto.OrderDto;
import com.satyam.entity.Order;
import com.satyam.entity.Product;
import com.satyam.entity.User;
import com.satyam.repo.AuthRepository;
import com.satyam.repo.OrderRepository;
import com.satyam.repo.UserProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

  
	private final UserProductRepository userproductRepository;
	private final OrderRepository orderRepository;
	private final AuthRepository authRepository;

   
	public boolean createOrder(OrderDto orderDto) {
		
		Product product=userproductRepository.findById(orderDto.getProductId()).orElse(null);
		User user=authRepository.findById(orderDto.getUserEmail()).orElse(null);
		if(user.getStatus().equals("BLOCKED")) {
			return false;
		}
		if(product!=null) {
		Order order=Order.builder()
				.productId(orderDto.getProductId())
				.userEmail(orderDto.getUserEmail())
				.totalPrice(orderDto.getQuantity()*product.getPrice())
				.quantity(orderDto.getQuantity())
				.status("ORDER_PLACED")
				.orderDateTime(LocalDateTime.now())
				.deliveredDate(LocalDateTime.now().plusDays(3))
				.build();
		orderRepository.save(order);
		
		product.setStock(product.getStock()-orderDto.getQuantity());
		userproductRepository.save(product);
		return true;
		
		}else {
			
			return false;
		}
		
		
	}


	public boolean cancleOrder(String orderId) {
		Order order=orderRepository.findById(orderId).orElse(null);
		if(order!=null) {
			order.setStatus("CANCELLED");
			orderRepository.save(order);
			return true;
		}
		return false;
	}

}

