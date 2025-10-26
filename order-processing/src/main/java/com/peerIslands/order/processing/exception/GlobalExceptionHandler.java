package com.peerIslands.order.processing.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.peerIslands.order.processing.utility.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<?> handleNotFound(OrderNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body( exceptionMessage(ex.getMessage() ,HttpStatus.NOT_FOUND.value()));
    }

	

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<?> handleBadState(IllegalStateException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exceptionMessage(ex.getMessage() ,HttpStatus.BAD_REQUEST.value()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<?> handleBadArgument(IllegalArgumentException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exceptionMessage(ex.getMessage() ,HttpStatus.BAD_REQUEST.value()));
    }
    
    private ErrorResponse exceptionMessage(String  message , int  errorCode) {
		ErrorResponse errorResponse = new ErrorResponse();
    	errorResponse.setMessage(message);
    	errorResponse.setStatus(errorCode);
    	errorResponse.setTimestamp(LocalDateTime.now());
		return errorResponse;
	}
}
