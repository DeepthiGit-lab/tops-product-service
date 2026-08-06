package com.tops.product.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.tops.product.dto.CommonApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	private static final Logger logger =
	        LoggerFactory.getLogger(GlobalExceptionHandler.class);

	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<CommonApiResponse<Void>> handleProductNotFoundException(ProductNotFoundException ex)
	{
		logger.error("Product Not Found : {}", ex.getMessage());
		
		ErrorResponse errorResponse = new ErrorResponse(
				LocalDateTime.now(),
				HttpStatus.NOT_FOUND.value(),
				HttpStatus.NOT_FOUND.getReasonPhrase(),
				ex.getMessage()
				); 
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
	            .body(CommonApiResponse.failure(
	                    HttpStatus.NOT_FOUND,
	                    ex.getMessage(),
	                    null));
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<CommonApiResponse<Map<String, String>>> handleValidationException(
	        MethodArgumentNotValidException ex) {

		logger.error("Validation Failed");
		
	    Map<String, String> errors = new HashMap<>();

	    ex.getBindingResult().getFieldErrors().forEach(error ->
	    { 
	    	
	    logger.error("{} : {}",
	            error.getField(),
	            error.getDefaultMessage());
	    
	            errors.put(error.getField(), error.getDefaultMessage());
	            
	            });

	    ValidationErrorResponse response = new ValidationErrorResponse(
	            LocalDateTime.now(),
	            HttpStatus.BAD_REQUEST.value(),
	            HttpStatus.BAD_REQUEST.getReasonPhrase(),
	            errors);

	    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	            .body(CommonApiResponse.failure(
	                    HttpStatus.BAD_REQUEST,
	                    "Validation Failed",
	                    errors));
	}
}
