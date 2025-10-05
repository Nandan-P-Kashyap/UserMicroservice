package com.user.exception;

import org.springframework.http.HttpStatus;

public enum ErrorCode {
    USER_NOT_FOUND("USER_404", "User not found", HttpStatus.NOT_FOUND),
    INVALID_CREDENTIALS("AUTH_401", "Invalid credentials", HttpStatus.UNAUTHORIZED),
    ACCOUNT_LOCKED("AUTH_403", "Account is locked", HttpStatus.FORBIDDEN),
    VALIDATION_ERROR("REQ_400", "Validation failed", HttpStatus.BAD_REQUEST),
	DATA_INTEGRITY("DATA_INTEGRITY", "Duplicate or invalid data!", HttpStatus.CONFLICT),
    FORBIDDEN("FORBIDDEN", "Access is denied", HttpStatus.FORBIDDEN),
    // Add others as needed
    ;

    private final String code;
    private final String message;
    private final HttpStatus status;

    ErrorCode(String code, String message , HttpStatus status) {
        this.code = code;
        this.message = message;
		this.status = status;
    }

    public String getCode() { return code; }
    public String getMessage() { return message; }
    public HttpStatus getStatus() {return status; }
    
}
