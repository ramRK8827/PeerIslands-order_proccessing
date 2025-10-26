package com.peerIslands.order.processing.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.peerIslands.order.processing.dto.CreateOrderRequest;
import com.peerIslands.order.processing.dto.UpdateStatusRequest;
import com.peerIslands.order.processing.entity.OrderEntity;
import com.peerIslands.order.processing.enume.OrderStatus;
import com.peerIslands.order.processing.service.OrderService;


@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/save")
    @ResponseStatus(HttpStatus.CREATED)
    public OrderEntity createOrder(@RequestBody CreateOrderRequest req) {
        return orderService.createOrder(req.getCustomerId(), req.getItems());
    }

    @GetMapping("/{orderId}")
    public OrderEntity getOrder(@PathVariable String orderId) {
        return orderService.getOrder(orderId);
    }

    @PutMapping("/status/{orderId}")
    public OrderEntity updateStatus(@PathVariable String orderId, @RequestBody UpdateStatusRequest req) {
        return orderService.updateStatus(orderId, req.getStatus());
    }

    @GetMapping
    public List<OrderEntity> listOrders(@RequestParam(value = "status", required = false) OrderStatus status) {
        return orderService.listAll(status);
    }

    @PostMapping("/cancel/{orderId}")
    public OrderEntity cancelOrder(@PathVariable String orderId) {
        return orderService.cancelOrder(orderId);
    }
}
