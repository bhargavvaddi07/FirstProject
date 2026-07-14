package com.flmfoods.service.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.flmfoods.Model.Item;
import com.flmfoods.controller.ItemController;
import com.flmfoods.dao.ItemRepository;
import com.flmfoods.dto.AddItemRequestDTO;
import com.flmfoods.dto.ItemResponseDTO;
import com.flmfoods.dto.UpdateItemRequestDTO;
import com.flmfoods.dto.UpdateRatingDTO;
import com.flmfoods.exceptions.InvalidRatingException;
import com.flmfoods.exceptions.ItemNotFoundException;
import com.flmfoods.service.ItemService;

@Service
public class ItemServiceImpl implements ItemService {
	
	@Autowired
	ItemRepository itemRepository;
	
	Logger logger = LoggerFactory.getLogger(ItemServiceImpl.class);
	
	@Override
	public ItemResponseDTO addItem(AddItemRequestDTO addItemRequestDTO) {
		// TODO Auto-generated method stub
		logger.trace("entered into add item method in service layer");
		logger.debug("received addItemRequestDTO - {}",addItemRequestDTO);
		logger.trace("copying the dto into item");
		Item item=new Item();
		item.setItemName(addItemRequestDTO.getItemName());
		item.setPrice(addItemRequestDTO.getPrice());
		item.setDiscount(addItemRequestDTO.getDiscount());
		item.setStockQuantity(addItemRequestDTO.getStockQuantity());
		item.setRating(0);
		
		logger.debug("Copied into item - {}",item);
		
		logger.trace("saving the item into DB");
		Item savedItem = itemRepository.save(item);
		
		logger.info("Item saved into db - {} ",savedItem);
		logger.trace("returning response to controller");
		ItemResponseDTO response = new ItemResponseDTO();
		BeanUtils.copyProperties(savedItem, response);
		logger.info("response returned - {}",response);
		logger.trace("returned response to controller");
		return response;
	}
	@Cacheable(value = "items")
	@Override
	public List<ItemResponseDTO> getAllItems() {
		// TODO Auto-generated method stub
		
		List<Item> items = itemRepository.findAll();
		List<ItemResponseDTO> list = items.stream().map(item -> 
		{ 
			ItemResponseDTO response = new ItemResponseDTO();
			BeanUtils.copyProperties(item, response);
			return response;
		}).toList();
		
		return list;
	}
	
	@Cacheable(value = "items")
	public ItemResponseDTO getItem(int id) {
		// TODO Auto-generated method stub
		Item item = itemRepository.findById(id).
				orElseThrow(() -> new ItemNotFoundException("item not found with id: " + id));
		ItemResponseDTO dto=new ItemResponseDTO();
		
		BeanUtils.copyProperties(item, dto);
		return dto;
		
	}

	public List<ItemResponseDTO> getItemByDiscountGreaterThan(Integer discount) {
		// TODO Auto-generated method stub
		if(discount == null) {
			List<Item> items = itemRepository.findAll();
			List<ItemResponseDTO> list = items.stream().map(item -> 
			{ 
				ItemResponseDTO response = new ItemResponseDTO();
				BeanUtils.copyProperties(item, response);
				return response;
			}).toList();
			  
			return list;
		}
		List<Item> items = itemRepository.findAll();
		List<ItemResponseDTO> list = items.stream().filter(item -> item.getDiscount() > 10)
		.map(item -> 
		{ 
			ItemResponseDTO response = new ItemResponseDTO();
			BeanUtils.copyProperties(item, response);
			return response;
		}).toList();
		return list;
	}
	
	@CacheEvict(value ="items", key="#id")
	public String deleteItem(int id) {
		// TODO Auto-generated method stub
		itemRepository.deleteById(id);
		return "Deleted item with id " + "- " + id ;
	}
	
	@CachePut(value = "items", key = "#user.id")
	public ItemResponseDTO updateItem(int id, UpdateItemRequestDTO updateItemRequestDTO) {
		// TODO Auto-generated method stub
		Item item = itemRepository.findById(id).get();
		BeanUtils.copyProperties(updateItemRequestDTO, item);
		Item savedItem = itemRepository.save(item);
		
		ItemResponseDTO dto = new ItemResponseDTO();
		BeanUtils.copyProperties(item,dto);
		return dto;
	}

	public ItemResponseDTO updateRating(UpdateRatingDTO updateRatingDTO) {
		// TODO Auto-generated method stub
		if(updateRatingDTO.getRating() >0 && updateRatingDTO.getRating() <5) {
			//updatedRating method returns the no.of ropws affected
	 itemRepository.updateRating(updateRatingDTO.getItemId(),updateRatingDTO.getRating());
		Item updatedItem = itemRepository.findById(updateRatingDTO.getItemId()).get();
		
		ItemResponseDTO dto = new ItemResponseDTO();
		BeanUtils.copyProperties(updatedItem, dto);
		return dto;
		}else {
			throw new InvalidRatingException("Invalid rating passed");
		}
	}

}
