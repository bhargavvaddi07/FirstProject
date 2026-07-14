package com.flmfoods.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name= "orderItems")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItem {
	
	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY)
	private int orderItemId;
	
	@ManyToOne
	@JoinColumn(name = "item_id")
	private Item item;
	
	@ManyToOne
	@JoinColumn(name="order_id")
	private Order order;
	
	private int quantity;
	
	private int price;

	public OrderItem(Item item, int quantity, int price) {
		super();
		this.item = item;
		this.quantity = quantity;
		this.price = price;
	}

	public OrderItem(int quantity, int price) {
		super();
		this.quantity = quantity;
		this.price = price;
	}
	
	
	
	
	
	
}
