package com.peerIslands.order.processing.service.impl;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.peerIslands.order.processing.entity.OrderEntity;
import com.peerIslands.order.processing.entity.OrderItem;
import com.peerIslands.order.processing.enume.OrderStatus;
import com.peerIslands.order.processing.exception.OrderNotFoundException;
import com.peerIslands.order.processing.repo.OrderRepository;
import com.peerIslands.order.processing.service.OrderService;

import jakarta.transaction.Transactional;

@Service
public class OrderServiceImpl implements OrderService {
	
	public final OrderRepository orderRepository;

	public OrderServiceImpl(OrderRepository orderRepository) {
		this.orderRepository = orderRepository;
	}

	@Override
	@Transactional
	public OrderEntity createOrder(Integer customerId, List<OrderItem> items) {
		 if (items == null || items.isEmpty()) {
	            throw new IllegalArgumentException("Order must contain at least one item");
	        }
	        OrderEntity order = new OrderEntity();
	        order.setCustomerId(customerId);
	        order.setOrderId(UUID.randomUUID().toString());
	        order.setItems(items);
	        order.setUpdatedAt(Instant.now());
	        order.setCreatedAt(Instant.now());
	        order.setStatus(OrderStatus.PENDING);
	        order.setTotalAmount(order.getTotalAmount());
	       
	        long totalAmount = items.stream()
	                .mapToLong(i -> i.getQuantity() * i.getUnitPrice())
	                .sum();
	        order.setTotalAmount(totalAmount);
	        items.forEach(item->item.setOrder(order));
	        return orderRepository.save(order);
	}

	@Override
	public OrderEntity getOrder(String orderId) {
		// TODO Auto-generated method stub
		return orderRepository.findById(orderId).orElseThrow(() -> new OrderNotFoundException("Order not found: " + orderId));
	}

	@Override
	@Transactional
	public OrderEntity updateStatus(String orderId, OrderStatus newStatus) {
		  OrderEntity order = getOrder(orderId);
	        order.setStatus(newStatus);
	        order.setUpdatedAt(Instant.now());
	        return orderRepository.save(order);
	}

	@Override
	@Transactional
	public OrderEntity cancelOrder(String orderId) {
		 OrderEntity order = getOrder(orderId);
	        if (order.getStatus() != OrderStatus.PENDING) {
	            throw new IllegalStateException("Order can be cancelled only when status is PENDING ");
	        }
	        order.setStatus(OrderStatus.CANCELLED);
	        order.setUpdatedAt(Instant.now());
	        return orderRepository.save(order);
	}

	@Override
	public List<OrderEntity> listAll(OrderStatus status) {
		 if (status == null) {
			 return orderRepository.findAll();
		 }
	        return orderRepository.findByStatus(status);
	}

	@Override
	 @Transactional
	public List<OrderEntity> promotePendingToProcessing() {
		 List<OrderEntity> pending = orderRepository.findByStatus(OrderStatus.PENDING);
	        for (OrderEntity o : pending) {
	            o.setStatus(OrderStatus.PROCESSING);
	            o.setUpdatedAt(Instant.now());
	            orderRepository.save(o);
	        }
	        return pending;
	}

}
