package com.flmfoods.service;

import java.util.List;

import com.flmfoods.dto.AddItemRequestDTO;
import com.flmfoods.dto.ItemResponseDTO;
import com.flmfoods.dto.OrderResponseDTO;
import com.flmfoods.dto.PlaceOrderRequestDTO;
import com.flmfoods.dto.UpdateItemRequestDTO;

public interface OrderService {
	
	public OrderResponseDTO placeOrder(PlaceOrderRequestDTO orderRequestDTO) ;
	
	
}
