package com.propertyapp.property.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

public class CustomAppException extends RuntimeException {

    private HttpStatus status;

	public CustomAppException(String message) {
        super(message);
    }

    public CustomAppException(String message, Throwable cause) {
        super(message, cause);
    }

	public CustomAppException(String string, HttpStatus status) {
		super(string);
        this.status = status;
	}

	public HttpStatusCode getStatus() {
		return null;
	}
}
