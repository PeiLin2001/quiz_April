package com.example.quiz.response;

import java.util.List;

import com.example.quiz.vo.AnswersVo;

public class StatisticsRes extends BasicResponse{
	private List<AnswersVo> answersVoList;

	public List<AnswersVo> getAnswersVoList() {
		return answersVoList;
	}

	public void setAnswersVoList(List<AnswersVo> answersVoList) {
		this.answersVoList = answersVoList;
	}

	public StatisticsRes() {
		super();
		// TODO Auto-generated constructor stub
	}

	public StatisticsRes(int stateCode, String message) {
		super(stateCode, message);
		// TODO Auto-generated constructor stub
	}

	public StatisticsRes(List<AnswersVo> answersVoList) {
		super();
		this.answersVoList = answersVoList;
	}

	public StatisticsRes(int stateCode, String message, List<AnswersVo> answersVoList) {
		super(stateCode, message);
		this.answersVoList = answersVoList;
	}
	
	
	
}
