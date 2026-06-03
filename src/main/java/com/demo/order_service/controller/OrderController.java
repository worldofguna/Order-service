package com.demo.order_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import com.demo.order_service.dto.OrderResponseDTO;
import com.demo.order_service.dto.ProductDTO;
import com.demo.order_service.entity.Order;
import com.demo.order_service.repository.OrderRepository;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/orders")
public class OrderController {

	@Autowired
	private OrderRepository repo;

	@Autowired
	private WebClient.Builder webClientBuilder;

	@PostMapping("/placeOrder")
	public Mono<ResponseEntity<OrderResponseDTO>> placeOrder(@RequestBody Order order) {
		return webClientBuilder.build().get()
				.uri("http://localhost:8081/products/"+ order.getProductId())
				.retrieve()
				.bodyToMono(ProductDTO.class).map(produtDTO -> {
					OrderResponseDTO responseDTO = new OrderResponseDTO();
					responseDTO.setProductId(order.getProductId());
					responseDTO.setQuantity(order.getQuantity());
					responseDTO.setProductName(produtDTO.getName());
					responseDTO.setProductPrice(produtDTO.getPrice());
					responseDTO.setToatlPrice(order.getQuantity() * produtDTO.getPrice());

					repo.save(order);
					responseDTO.setOrderId(order.getId());
					return ResponseEntity.ok(responseDTO);
				});

	}

	@GetMapping
	public List<Order> getAllOrders() {
		return repo.findAll();
	}

	@GetMapping("/{orderId}")
	public ResponseEntity<Order> getAllOrders(@PathVariable Long orderId) {
		Order order =  repo.findById(orderId).orElseThrow(()-> new RuntimeException("No OrderId fOUND"));
		return ResponseEntity.ok(order);
	}
}
