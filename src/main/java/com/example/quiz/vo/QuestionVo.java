package com.example.quiz.vo;

import java.util.List;

import com.example.quiz.constant.ValidMessage;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class QuestionVo {
	
	
	private int quizId;
	
	@Min(value = 1, message = ValidMessage.QUESTION_ID_ERROR)
	private int questionId;

	@NotBlank(message = ValidMessage.QUESTION_ERROR)
	private String question_name;
	
	@NotBlank(message = ValidMessage.TYPE_ERROR)
	private String type;
	
	private String options;
	
	private boolean required;
	
	private List<String> optionsList;
	
	
	public QuestionVo() {
		super();
	}

	public QuestionVo(int quizId, int questionId,
			String question_name, String type,
			String options, boolean required, List<String> optionsList) {
		super();
		this.quizId = quizId;
		this.questionId = questionId;
		this.question_name = question_name;
		this.type = type;
		this.options = options;
		this.required = required;
		this.optionsList = optionsList;
	}


	public int getQuizId() {
		return quizId;
	}

	public void setQuizId(int quizId) {
		this.quizId = quizId;
	}

	public int getQuestionId() {
		return questionId;
	}

	public void setQuestionId(int questionId) {
		this.questionId = questionId;
	}

	public String getQuestion_name() {
		return question_name;
	}

	public void setQuestion_name(String question_name) {
		this.question_name = question_name;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getOptions() {
		return options;
	}

	public void setOptions(String options) {
		this.options = options;
	}

	public boolean isRequired() {
		return required;
	}

	public void setRequired(boolean required) {
		this.required = required;
	}

	public List<String> getOptionsList() {
		return optionsList;
	}

	public void setOptionsList(List<String> optionsList) {
		this.optionsList = optionsList;
	}
	
	
	
}
