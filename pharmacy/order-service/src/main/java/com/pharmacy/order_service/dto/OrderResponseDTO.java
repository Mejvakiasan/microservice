package com.pharmacy.order_service.dto;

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
	private double totalPrice;
	
	// product Details
	
	private String productName;
	private double productPrice;
	

}
