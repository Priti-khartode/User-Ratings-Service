package com.cwh.user.service.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.cwh.user.service.payload.ApiResourse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiResourse> handlerResourseNotFoundException(ResourceNotFoundException ex){
		String message = ex.getMessage();
	ApiResourse response = ApiResourse.builder().message(message).success(true).status(HttpStatus.NOT_FOUND).build();
		return new ResponseEntity<ApiResourse>(response,HttpStatus.NOT_FOUND);
		
	}
}
