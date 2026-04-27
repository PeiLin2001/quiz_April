package com.example.quiz.response;

public class BasicResponse {
	private int stateCode;
	private String message;
	
	
	//Constructor
	public BasicResponse() {
		super();
	}


	public BasicResponse(int stateCode, String message) {
		super();
		this.stateCode = stateCode;
		this.message = message;
	}
	
	

	
	// Getter and Setter
	public int getStateCode() {
		return stateCode;
	}


	public void setStateCode(int stateCode) {
		this.stateCode = stateCode;
	}


	public String getMessage() {
		return message;
	}


	public void setMessage(String message) {
		this.message = message;
	}
}
