package com.flmfoods.dto;

import com.flmfoods.Model.Item;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateItemRequestDTO {
	
	
	private int price;
	
	private String itemName;
	
	private int stockQuantity;
	
	private int discount;
	
	private int rating;
}
