package com.aja.exception;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {




	// 400 validation error(post use)

	@ExceptionHandler(MethodArgumentNotValidException.class)

	public ResponseEntity<ApiResponse> handleValidation(MethodArgumentNotValidException ex) {
 
		Map<String, String> errors = new LinkedHashMap<>();
 
		ex.getBindingResult().getFieldErrors()

				.forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
 
		ApiResponse response = new ApiResponse(LocalDateTime.now(), HttpStatus.BAD_REQUEST.value(), "Validation failed",

				errors);
 
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

	}


 
	// 400 - Invalid JSON (post use)

//[	{

//		  "productName": "Samsung TV",

//		  "brand": "Samsung"]
 
	@ExceptionHandler(HttpMessageNotReadableException.class)

	public ResponseEntity<ApiResponse> handleInvalidJson(HttpMessageNotReadableException ex) {
 
		ApiResponse response = new ApiResponse(LocalDateTime.now(), HttpStatus.BAD_REQUEST.value(),

				"Invalid request body or JSON format");
 
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

	}



	// 404 - URL not found(give wrong url)(get use)

	@ExceptionHandler(NoResourceFoundException.class)

	public ResponseEntity<ApiResponse> handleUrlNotFound(NoResourceFoundException ex) {
 
		ApiResponse response = new ApiResponse(LocalDateTime.now(), HttpStatus.NOT_FOUND.value(), "URL not found");
 
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);

	}



	// 404 - Resource not found(id didn't have)(get use)

	@ExceptionHandler(ResourceNotFoundException.class)

	public ResponseEntity<ApiResponse> handleResourceNotFoundException(ResourceNotFoundException ex) {
 
		ApiResponse response = new ApiResponse(LocalDateTime.now(), HttpStatus.NOT_FOUND.value(), ex.getMessage());
 
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);

	}



 
	// 409 - Duplicate resource(Duplicate values )(post use)

	@ExceptionHandler(DuplicateResourceException.class)

	public ResponseEntity<ApiResponse> handleDuplicate(DuplicateResourceException ex) {
 
		ApiResponse response = new ApiResponse(LocalDateTime.now(), HttpStatus.CONFLICT.value(), ex.getMessage());
 
		return ResponseEntity.status(HttpStatus.CONFLICT).body(response);

	}



	// 409 - Database constraint violation(post use)

//	[{

//		  "productName": "Test Product",

//		  "brand": "Test Brand",

//		  "category": "Electronics",

//		  "price": 1000,

//		  "mrp": 1200,

//		  "discountPercentage": 10,

//		  "gstPercentage": 18,

//		  "quantity": 2,

//		  "sku": "TEST-SKU-999"

//		} ]

	@ExceptionHandler(DataIntegrityViolationException.class)

	public ResponseEntity<ApiResponse> handleDataIntegrity(DataIntegrityViolationException ex) {
 
		ApiResponse response = new ApiResponse(LocalDateTime.now(), HttpStatus.CONFLICT.value(),

				"Database constraint violation");
 
		return ResponseEntity.status(HttpStatus.CONFLICT).body(response);

	}



 
	// 405 - Unsupported HTTP method(proper http methods use otherwise inproper methods use give error 405)

	@ExceptionHandler(HttpRequestMethodNotSupportedException.class)

	public ResponseEntity<ApiResponse> handleMethodNotAllowed(HttpRequestMethodNotSupportedException ex) {
 
		ApiResponse response = new ApiResponse(LocalDateTime.now(), HttpStatus.METHOD_NOT_ALLOWED.value(),

				"HTTP method not allowed");
 
		return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(response);

	}
 
	


	// 415 - Unsupported content type(post use but select in Body to json to text .so we can select text give the error 415)

	@ExceptionHandler(HttpMediaTypeNotSupportedException.class)

	public ResponseEntity<ApiResponse> handleUnsupportedMediaType(HttpMediaTypeNotSupportedException ex) {
 
		ApiResponse response = new ApiResponse(LocalDateTime.now(), HttpStatus.UNSUPPORTED_MEDIA_TYPE.value(),

				"Unsupported request content type");
 
		return ResponseEntity.status(HttpStatus.UNSUPPORTED_MEDIA_TYPE).body(response);

	}



 
	// 500 - Unexpected server error(get use for ex:http://localhost:8080/api/products/test give error 500 because i am not give test)

	@ExceptionHandler(Exception.class)

	public ResponseEntity<ApiResponse> handleGeneral(Exception ex) {
 
		ApiResponse response = new ApiResponse(LocalDateTime.now(), HttpStatus.INTERNAL_SERVER_ERROR.value(),

				"An unexpected server error occurred");
 
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);

	}

}



