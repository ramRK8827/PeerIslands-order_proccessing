package com.peerIslands.order.processing.shedular;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.peerIslands.order.processing.service.OrderService;

@Component
public class ScheduledTasks {
    private static final Logger log = LoggerFactory.getLogger(ScheduledTasks.class);
    private final OrderService orderService;

    public ScheduledTasks(OrderService orderService) {
        this.orderService = orderService;
    }

    @Scheduled(fixedRateString = "${orders.schedule.ms:60000}")
    public void promotePendingOrders() {
        var promoted = orderService.promotePendingToProcessing();
        if (!promoted.isEmpty()) {
            log.info("Promoted {} pending orders to PROCESSING", promoted.size());
        } else {
            log.debug("No pending orders to promote");
        }
    }
}
