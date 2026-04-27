package com.example.quiz.response;

import java.util.List;

import com.example.quiz.entity.Quiz;

public class GetQuizListRes extends BasicResponse{
	private List<Quiz> quizList;

	public List<Quiz> getQuizList() {
		return quizList;
	}

	public void setQuizList(List<Quiz> quizList) {
		this.quizList = quizList;
	}

	public GetQuizListRes() {
		super();
	}

	public GetQuizListRes(int stateCode, String message) {
		super(stateCode, message);
	}

	public GetQuizListRes(int stateCode, String message, List<Quiz> quizList) {
		super(stateCode, message);
		this.quizList = quizList;
	}
	
	
}
