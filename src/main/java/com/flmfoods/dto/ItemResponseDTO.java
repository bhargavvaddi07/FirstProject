package com.flmfoods.dto;

import com.flmfoods.Model.Item;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemResponseDTO {
	
	private int itemId;
	private int price;
	
	private String itemName;
	
	private int stockQuantity;
	
	private double rating;
	
	private int discount;
}
