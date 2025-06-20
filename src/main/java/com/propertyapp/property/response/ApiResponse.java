package com.propertyapp.property.response;



import java.time.LocalDateTime;

public class ApiResponse<T> {
    private int code;
    private String message;
    private LocalDateTime timestamp;
    private String error;
    private T data;


    public ApiResponse(int code, String message, LocalDateTime timestamp, String error, T data) {
        this.code = code;
        this.message = message;
        this.timestamp = timestamp;
        this.error = error; // This can be null
        this.data = data;
    }

    public ApiResponse(String string, boolean b) {
	}

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

	public ApiResponse() {
		super();
	}
    
    
}
