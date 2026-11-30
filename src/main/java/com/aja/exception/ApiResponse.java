package com.aja.exception;

import java.time.LocalDateTime;
import java.util.Map;

public class ApiResponse {
	private LocalDateTime timeStamp;
	private int status;
	private String message;
	private Map<String,String> error;
	public LocalDateTime getTimeStamp() {
		return timeStamp;
	}
	public void setTimeStamp(LocalDateTime timeStamp) {
		this.timeStamp = timeStamp;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public Map<String, String> getError() {
		return error;
	}
	public void setError(Map<String, String> error) {
		this.error = error;
	}
	public ApiResponse(LocalDateTime timeStamp, int status, String message, Map<String, String> error) {
		super();
		this.timeStamp = timeStamp;
		this.status = status;
		this.message = message;
		this.error = error;
	}
	public ApiResponse(LocalDateTime timeStamp, int status, String message) {
		super();
		this.timeStamp = timeStamp;
		this.status = status;
		this.message = message;
	}
	

}
