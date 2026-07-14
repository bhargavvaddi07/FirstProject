package com.flmfoods.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flmfoods.Model.Item;
import com.flmfoods.Model.Order;
import com.flmfoods.Model.OrderItem;
import com.flmfoods.dao.ItemRepository;
import com.flmfoods.dao.OrderRepository;
import com.flmfoods.dto.OrderItemRequestDTO;
import com.flmfoods.dto.OrderItemResponseDTO;
import com.flmfoods.dto.OrderResponseDTO;
import com.flmfoods.dto.PlaceOrderRequestDTO;
import com.flmfoods.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService {
	
	@Autowired
	ItemRepository itemRepository;
	
	@Autowired
	OrderRepository orderRepository;

	@Override
	public OrderResponseDTO placeOrder(PlaceOrderRequestDTO orderRequestDTO) {
		// TODO Auto-generated method stub
		
		List<OrderItemRequestDTO> orderItemRequestList = orderRequestDTO.getOrderItemRequestDTOList();
		
		List<OrderItem> orderItemsList = new ArrayList<OrderItem>();
		Order order =new Order();
		
		int finalPrice=0;
		
		for (OrderItemRequestDTO orderItemDTO : orderItemRequestList) {
			int itemId = orderItemDTO.getItemId();
			Item item = itemRepository.findById(itemId).get();
			
			OrderItem orderItem = new OrderItem();
			orderItem.setItem(item);
			orderItem.setQuantity(orderItemDTO.getQuantity());
			if(orderItem.getQuantity() <= item.getStockQuantity()) {
			int orderItemPrice = orderItem.getQuantity() * item.getPrice();
			orderItem.setPrice(orderItemPrice );
			finalPrice = finalPrice + orderItemPrice;
			orderItem.setOrder(order);
			
			orderItemsList.add(orderItem);
			//Code to update the quantity
			item.setStockQuantity(item.getStockQuantity()-orderItem.getQuantity());
			itemRepository.save(item);
			}
			
		}
		
		
		
		order.setOrderItems(orderItemsList);
		order.setPrice(finalPrice);
		
		if(!order.getOrderItems().isEmpty()) {
			
		
		
		Order savedOrder = orderRepository.save(order);
		
		OrderResponseDTO orderResponseDTO = new OrderResponseDTO();
		
		List<OrderItemResponseDTO> orderItemResponseDTOs = new ArrayList<OrderItemResponseDTO>();
		List<OrderItem> orderItems = savedOrder.getOrderItems();
		
		for(OrderItem orderItem:orderItems) {
			OrderItemResponseDTO orderItemResponseDTO = new OrderItemResponseDTO();
			orderItemResponseDTO.setItemName(orderItem.getItem().getItemName());
			orderItemResponseDTO.setQuantity(orderItem.getQuantity());
			orderItemResponseDTO.setPrice(orderItem.getItem().getPrice());
			orderItemResponseDTO.setSubTotal(orderItem.getPrice());
			orderItemResponseDTOs.add(orderItemResponseDTO);
		}
		orderResponseDTO.setOrderId(order.getOrderId());
		orderResponseDTO.setOrderItemResponseDTO(orderItemResponseDTOs);
		orderResponseDTO.setTotalPrice(order.getPrice());
		
		return orderResponseDTO;
	}
	
	return null;
	}
}
