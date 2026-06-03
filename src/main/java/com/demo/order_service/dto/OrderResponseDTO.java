package com.demo.order_service.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponseDTO {
	
	private Long orderId;
	private Long productId;
	private int quantity;
	private double toatlPrice;
	
	private String productName;
	private double productPrice;

}
