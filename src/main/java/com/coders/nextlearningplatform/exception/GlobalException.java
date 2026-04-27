package com.coders.nextlearningplatform.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.coders.nextlearningplatform.responsedto.ApiResponse;

@RestControllerAdvice
public class GlobalException  {
	
	@ExceptionHandler(StudentnotFoundException.class)
	public ResponseEntity<ApiResponse<Object>> handleNotFound(StudentnotFoundException ex){
		
		return new ResponseEntity<>(new ApiResponse<>(false,ex.getMessage(),null), HttpStatus.NOT_FOUND);
		
	}
	
	
}
