package com.example.quiz.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "questions")
@IdClass(value=QuestionId.class)
public class Questions {
	@Id
	@Column(name = "quiz_id")
	private int quizId;
	
	@Id
	@Column(name = "question_id")
	private int questionId;
	
	@Column(name = "question_name")
	private String question_name;
	
	@Column(name = "question_type")
	private String type;
	
	@Column(name = "options")
	private String options;

	@Column(name = "requires")
	private boolean required;

	
	//G&S
	public int getQuiz_id() {
		return quizId;
	}

	public void setQuiz_id(int quiz_id) {
		this.quizId = quiz_id;
	}

	public int getQuestion_id() {
		return questionId;
	}

	public void setQuestion_id(int question_id) {
		this.questionId = question_id;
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

	public boolean isRequired() {
		return required;
	}

	public void setRequired(boolean required) {
		this.required = required;
	}

	public String getOptions() {
		return options;
	}

	public void setOptions(String options) {
		this.options = options;
	}
	
	

}
