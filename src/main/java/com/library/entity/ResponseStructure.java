package com.library.entity;

public class ResponseStructure<T> {

	private String message;
	private int StatusCode;
	private T data;
	public ResponseStructure(String message, int statusCode, T data) {
		super();
		this.message = message;
		StatusCode = statusCode;
		this.data = data;
	}
	public ResponseStructure() {
		super();
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public int getStatusCode() {
		return StatusCode;
	}
	public void setStatusCode(int statusCode) {
		StatusCode = statusCode;
	}
	public T getData() {
		return data;
	}
	public void setData(T data) {
		this.data = data;
	}
	
	
}
