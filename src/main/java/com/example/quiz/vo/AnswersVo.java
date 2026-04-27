package com.example.quiz.vo;

import java.util.List;

import com.example.quiz.constant.ValidMessage;

import jakarta.validation.constraints.Min;

// 此 class 是來自 FillinRequest
// 一個AnswersVo表示一個問題的答案
public class AnswersVo {
	@Min(value = 1, message = ValidMessage.QUESTION_ID_ERROR)
	private int questionId;
	
	// 有非必填的所以不用限制
	private List<String> answerList;

	// 為了給FillinServece用 需要生成建構方法
	public AnswersVo() {
		super();
		// TODO Auto-generated constructor stub
	}

	public AnswersVo(int questionId, List<String> answerList) {
		super();
		this.questionId = questionId;
		this.answerList = answerList;
	}

	public int getQuestionId() {
		return questionId;
	}

	public void setQuestionId(int questionId) {
		this.questionId = questionId;
	}

	public List<String> getAnswerList() {
		return answerList;
	}

	public void setAnswerList(List<String> answerList) {
		this.answerList = answerList;
	}
}
