package com.example.quiz.request;

import java.util.List;

import com.example.quiz.constant.ValidMessage;
import com.example.quiz.entity.Quiz;
import com.example.quiz.vo.QuestionVo;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

public class CreateQuizReq {
	// 1. 檢查基本資料型態 e.g., 檢查年齡是否 @Min(18)。這個範例剛好沒有
	// 2. 檢查字串 e.g.,檢查字串是否 @NotBlank。這個範例剛好沒有
	// 3. 檢查類別
		// 檢查類別本身 (因為他是CreateQuizReq的屬性之一)
		// 檢查類別裡面的屬性 --> 用 @Valid 讓屬性中的屬性生效
	@Valid
	@NotNull(message = ValidMessage.QUIZ_IS_NULL)
	private Quiz quiz;
	
	// NotEmpty 限制屬性不能是null或長度為0(對象可以是字串或集合類)
	@Valid
	@NotNull
	private List<QuestionVo> questionVoList;
	
	// G&S
	public Quiz getQuiz() {
		return quiz;
	}
	public void setQuiz(Quiz quiz) {
		this.quiz = quiz;
	}
	public List<QuestionVo> getQuestionVoList() {
		return questionVoList;
	}
	public void setQuestionVoList(List<QuestionVo> questionList) {
		this.questionVoList = questionList;
	}
	
	
}
