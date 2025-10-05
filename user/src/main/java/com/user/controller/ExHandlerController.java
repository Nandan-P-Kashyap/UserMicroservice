package com.user.controller;

import java.nio.file.AccessDeniedException;
import java.time.LocalDateTime;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.user.dto.ErrorMessageDto;
import com.user.exception.BusinessException;
import com.user.exception.ErrorCode;

import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class ExHandlerController {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorMessageDto> handle400(MethodArgumentNotValidException ex) {
		String errorMessageString = ex.getBindingResult().getAllErrors().stream().map(e -> e.getDefaultMessage())
				.collect(Collectors.joining(", "));

		ErrorMessageDto errorMessageDto = new ErrorMessageDto(LocalDateTime.now(), errorMessageString,
				HttpStatus.BAD_REQUEST.toString(), "support@yourapp.com");
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorMessageDto);
	}

	@ExceptionHandler(BusinessException.class)
	public ResponseEntity<ErrorMessageDto> handleBusinessException(BusinessException ex) {
		ErrorCode errorcode = ex.getErrorCode();
		ErrorMessageDto dto = new ErrorMessageDto(LocalDateTime.now(), ex.getMessage(), errorcode.getCode(),
				"support@yourapp.com");
		return ResponseEntity.status(errorcode.getStatus()).body(dto);
	}
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorMessageDto> handleGeneric(Exception ex) {
	    ErrorMessageDto dto = new ErrorMessageDto(
	        LocalDateTime.now(),
	        "An unexpected error occurred.",
	        "GENERIC_ERROR",
	        "support@yourapp.com"
	    );
	    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(dto);
	}
	@ExceptionHandler(AccessDeniedException.class)
	public ResponseEntity<ErrorMessageDto> handleAccessDenied(AccessDeniedException ex) {
	    ErrorMessageDto dto = new ErrorMessageDto(
	        LocalDateTime.now(),
	        "You do not have permission to access this resource.",
	        ErrorCode.FORBIDDEN.getCode(),
	        "support@yourapp.com"
	    );
	    return ResponseEntity.status(HttpStatus.FORBIDDEN).body(dto);
	}
	
	@ExceptionHandler(HttpRequestMethodNotSupportedException.class)
	public ResponseEntity<ErrorMessageDto> handleMethodNotSupported(HttpRequestMethodNotSupportedException ex) {
	    ErrorMessageDto dto = new ErrorMessageDto(
	        LocalDateTime.now(),
	        "Request method not supported.",
	        ErrorCode.FORBIDDEN.getCode(),
	        "support@yourapp.com"
	    );
	    return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(dto);
	}
	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<ErrorMessageDto> handleConstraintViolation(ConstraintViolationException ex) {
	    String errorMessageString = ex.getConstraintViolations().stream()
	        .map(v -> v.getMessage())
	        .collect(Collectors.joining(", "));
	    ErrorMessageDto dto = new ErrorMessageDto(
	        LocalDateTime.now(),
	        errorMessageString,
	        ErrorCode.VALIDATION_ERROR.getCode(),
	        "support@yourapp.com"
	    );
	    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(dto);
	}
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ErrorMessageDto> handleInvalidJson(HttpMessageNotReadableException ex) {
	    ErrorMessageDto dto = new ErrorMessageDto(
	        LocalDateTime.now(),
	        "Malformed JSON or invalid field types.",
	        ErrorCode.VALIDATION_ERROR.getCode(),
	        "support@yourapp.com"
	    );
	    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(dto);
	}

}