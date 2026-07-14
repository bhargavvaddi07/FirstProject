package com.flmfoods.dto;

import com.flmfoods.Model.Item;
import com.flmfoods.Model.Order;
import com.flmfoods.Model.OrderItem;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemRequestDTO {
	
	private int itemId;
	
	private int quantity;

}
