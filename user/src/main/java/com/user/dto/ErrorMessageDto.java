package com.user.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class ErrorMessageDto {
	private LocalDateTime timestamp;
	String message;
	String errorCode;
	String  contactEmailId;

}
