package com.example.quiz.response;

import java.util.List;

import com.example.quiz.vo.QuestionVo;

public class GetQuestionListRes extends BasicResponse{
	// 把資料庫中的字串，轉回前端可接受的格式，再response回前端
	private List<QuestionVo> questionVoList;

	public GetQuestionListRes() {
		super();
		// TODO Auto-generated constructor stub
	}

	public GetQuestionListRes(int stateCode, String message) {
		super(stateCode, message);
		// TODO Auto-generated constructor stub
	}

	public GetQuestionListRes(int stateCode, String message, List<QuestionVo> questionVoList) {
		super(stateCode, message);
		this.questionVoList = questionVoList;
	}

	public List<QuestionVo> getQuestionVoList() {
		return questionVoList;
	}

	public void setQuestionVoList(List<QuestionVo> questionVoList) {
		this.questionVoList = questionVoList;
	}

	
	
}
