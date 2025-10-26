package com.peerIslands.order.processing.utility;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

@Component
public  class ErrorResponse {
	private String message;
    private int status;
    private LocalDateTime timestamp;
    
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public LocalDateTime getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

    

    }