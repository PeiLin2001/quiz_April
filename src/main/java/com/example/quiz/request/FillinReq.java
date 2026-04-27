package com.example.quiz.request;

import java.util.List;

import com.example.quiz.constant.ValidMessage;
import com.example.quiz.vo.AnswersVo;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;

public class FillinReq {
//填寫日期用自動生成的 所以基本上就送這四個過來
	
	@Min(value = 1, message = ValidMessage.QUIZ_ID_ERROR)
	private int quizId;
	
	
	@NotEmpty(message = ValidMessage.EMAIL_ERROR)
	private String email;
	
//	以下移動至AnswersVo
//	@Min(value = 1, message = ValidMessage.QUESTION_ID_ERROR)
//	private int questionId;
//	
//	// 有非必填的所以不用限制
//	private List<String> answerList;
	
	@Valid // 嵌套驗證 : 因為AnswersVo 中的 questionId 有檢查；但AnswersVoList本身不用檢查，因為有可能本身都是非必填題(極端情況)
	private List<AnswersVo> answersVoList;

	public int getQuizId() {
		return quizId;
	}

	public void setQuizId(int quizId) {
		this.quizId = quizId;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public List<AnswersVo> getAnswersVoList() {
		return answersVoList;
	}

	public void setAnswersVoList(List<AnswersVo> answersVoList) {
		this.answersVoList = answersVoList;
	}
	
	
}
