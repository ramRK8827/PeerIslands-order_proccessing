package com.peerIslands.order.processing.service;

import java.util.List;

import com.peerIslands.order.processing.entity.OrderEntity;
import com.peerIslands.order.processing.entity.OrderItem;
import com.peerIslands.order.processing.enume.OrderStatus;



public interface OrderService {
	
	  public OrderEntity createOrder(Integer customerId, List<OrderItem> items);
	  public OrderEntity getOrder(String orderId);
	  public OrderEntity updateStatus(String orderId, OrderStatus newStatus);
	  public OrderEntity cancelOrder(String orderId);
	  public List<OrderEntity> listAll(OrderStatus status);
	  public List<OrderEntity> promotePendingToProcessing();

}
