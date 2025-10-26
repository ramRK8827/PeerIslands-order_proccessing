package com.peerIslands.order.processing.dto;

import java.util.List;

import com.peerIslands.order.processing.entity.OrderItem;

public class CreateOrderRequest {
	
	 private Integer customerId;
	 private List<OrderItem> items;
	public Integer getCustomerId() {
		return customerId;
	}
	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}
	public List<OrderItem> getItems() {
		return items;
	}
	public void setItems(List<OrderItem> items) {
		this.items = items;
	}

	 
}
