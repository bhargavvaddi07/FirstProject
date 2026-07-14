package com.flmfoods.Model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="Items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Item {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int itemId;
	private int price;
	
	private String itemName;
	
	private int stockQuantity;
	
	@OneToMany(mappedBy="item")
	private List<OrderItem> orderItems;
	
	private double rating;
	
	private int discount;

	public Item(int price, String itemName, int stockQuantity, double rating, int discount) {
		super();
		this.price = price;
		this.itemName = itemName;
		this.stockQuantity = stockQuantity;
		this.rating = rating;
		this.discount = discount;
	}
	
	

}
