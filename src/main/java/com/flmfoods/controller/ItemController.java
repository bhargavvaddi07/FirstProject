package com.flmfoods.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.flmfoods.dto.AddItemRequestDTO;
import com.flmfoods.dto.ItemResponseDTO;
import com.flmfoods.dto.UpdateItemRequestDTO;
import com.flmfoods.dto.UpdateRatingDTO;
import com.flmfoods.service.impl.ItemServiceImpl;

@RestController
@RequestMapping("/items")
public class ItemController {
	
	@Autowired
	ItemServiceImpl itemServiceImpl;
	
	Logger logger = LoggerFactory.getLogger(ItemController.class);
	
	@PostMapping("/add")
	public ResponseEntity<ItemResponseDTO> addItem(@RequestBody AddItemRequestDTO addItemRequestDTO) {
		logger.trace("Request recieved to add item in controller");
		logger.debug("Received ItemRequestDTO,{}",addItemRequestDTO);
		logger.trace("calling service from controller");
		ItemResponseDTO dto = itemServiceImpl.addItem(addItemRequestDTO);
		logger.trace("received response from Item Service");
		logger.trace("Sending response");
		logger.info("Returning itemresponsedto - {}",dto);
		return new ResponseEntity<>(dto,HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<ItemResponseDTO>> getAllItems(){
		logger.info("Request recieved to get all items in controller");
		List<ItemResponseDTO> allItems = itemServiceImpl.getAllItems();
		logger.info("Response being sent to client");
		return ResponseEntity.ok(allItems);
	}
	
	@GetMapping("/{id}")
	public ItemResponseDTO getItem(@PathVariable int id) {
		return itemServiceImpl.getItem(id);
	}
	
	@GetMapping("/byDiscount")
	public List<ItemResponseDTO> getItemByDiscountGreaterThan(@RequestParam(required=false) Integer discount) {
		return itemServiceImpl.getItemByDiscountGreaterThan(discount);
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteItemById(@PathVariable int id) {
		return itemServiceImpl.deleteItem(id);
	}
	
	@PutMapping("/update/{id}")
	public ItemResponseDTO updateItem(@PathVariable int id,@RequestBody UpdateItemRequestDTO updateItemRequestDTO) {
		return itemServiceImpl.updateItem(id,updateItemRequestDTO);
	}
	
	@PutMapping("/rating")
	public ItemResponseDTO updateRating(@RequestBody UpdateRatingDTO updateRatingDTO) {
		return itemServiceImpl.updateRating(updateRatingDTO);
	}
}
