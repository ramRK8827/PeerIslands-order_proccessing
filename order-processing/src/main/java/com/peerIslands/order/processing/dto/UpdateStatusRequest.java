package com.peerIslands.order.processing.dto;

import com.peerIslands.order.processing.enume.OrderStatus;

public class UpdateStatusRequest {
	  private OrderStatus status;
      public OrderStatus getStatus() {
    	  return status;
    	  }
      public void setStatus(OrderStatus status) {
    	  this.status = status;
    	  }
 

}
