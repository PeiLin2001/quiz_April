package com.example.quiz.response;

import java.util.List;

import com.example.quiz.vo.FeedbackVo;

public class FeedbackRes extends BasicResponse{
	
	private int quizId;
//
//	// When more than one user
//		private User user;
//		
//		// From FillinReq
//		private List<AnswersVo> answersVoList;
//		
//		private LocalDate fillinDate;
	
	
	// 一個 FeedbackVo 代表一位使用者對特定一份問卷的回答
	private List<FeedbackVo> feedbackVoList;

	public FeedbackRes() {
		super();
		// TODO Auto-generated constructor stub
	}

	public FeedbackRes(int stateCode, String message) {
		super(stateCode, message);
		// TODO Auto-generated constructor stub
	}

	public FeedbackRes(int quizId, List<FeedbackVo> feedbackVoList) {
		super();
		this.quizId = quizId;
		this.feedbackVoList = feedbackVoList;
	}

	public FeedbackRes(int stateCode, String message, int quizId, List<FeedbackVo> feedbackVoList) {
		super(stateCode, message);
		this.quizId = quizId;
		this.feedbackVoList = feedbackVoList;
	}

	public int getQuizId() {
		return quizId;
	}

	public void setQuizId(int quizId) {
		this.quizId = quizId;
	}

	public List<FeedbackVo> getFeedbackVoList() {
		return feedbackVoList;
	}

	public void setFeedbackVoList(List<FeedbackVo> feedbackVoList) {
		this.feedbackVoList = feedbackVoList;
	}
	
	
}
