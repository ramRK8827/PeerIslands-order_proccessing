package com.peerIslands.order.processing.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.peerIslands.order.processing.entity.OrderEntity;
import com.peerIslands.order.processing.enume.OrderStatus;

import java.util.List;

public interface OrderRepository extends JpaRepository<OrderEntity, String> {
    List<OrderEntity> findByStatus(OrderStatus status);
}
