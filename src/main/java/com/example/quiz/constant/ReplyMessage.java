package com.example.quiz.constant;

public enum ReplyMessage {
	
	SUCCESS(200, "Success!!"),//
	PARAM_EMAIL_ERROR(400, "Param email error"),//
	PARAM_NAME_ERROR(400, "Param name error"),//
	PARAM_AGE_ERROR(400, "Param age error"),//
	PARAM_PWD_ERROR(400, "Param pwd error"),//
	END_DATE_ERROR(400, "Start date cannot be later than enddat"),//
	START_DATE_ERROR(400, "Start date cannot be earlier than today"),//
	QUIZ_ID_ERROR(400, "The quiz_id is error"),//
	QUIZ_ID_MISMATCH(400, "The quiz_id mismatches"),//
	PARAM_NOT_FOUND(404, "Not found"),
	QUIZ_NOT_FOUND(404, "Not found"),
	TYPE_ERROR(404, "Not found"),
	ANSWERS_IS_REQUIRED(400, "The question is required!"),
	OPTIONS_IS_EMPTY(400, "Options is empty!"),
	OPTIONS_ANSWER_MISMATCH(400, "Options and answers mismatch!"),
	ONLY_ONE_ANSWER_ALLOWED(400, "Only one answer allowed"),
	ANSWERS_PARSER_ERROR(400, "Options parser error"),
	QUIZ_UPDATE_NOT_ALLOWED(400, "quiz update not allowed!!"),
	OPTIONS_PARSER_ERROR(400, "Options parser error");
	
	private int code;
	private String message;
	
	private ReplyMessage(int code, String message) {
		this.code = code;
		this.message = message;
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
	
	
}
