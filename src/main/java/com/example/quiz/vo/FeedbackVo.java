package com.example.quiz.vo;

import java.time.LocalDate;
import java.util.List;

import com.example.quiz.entity.User;

// 一個 FeedbackVo 代表一位使用者對特定一份問卷的回答
public class FeedbackVo {
	// When more than one user
		private User user;
	
		// From FillinReq
		private List<AnswersVo> answersVoList;
	
		private LocalDate fillinDate;

	public FeedbackVo() {
			super();
			// TODO Auto-generated constructor stub
		}

	public FeedbackVo(User user, List<AnswersVo> answersVoList, LocalDate fillinDate) {
		super();
		this.user = user;
		this.answersVoList = answersVoList;
		this.fillinDate = fillinDate;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public List<AnswersVo> getAnswersVoList() {
		return answersVoList;
	}

	public void setAnswersVoList(List<AnswersVo> answersVoList) {
		this.answersVoList = answersVoList;
	}

	public LocalDate getFillinDate() {
		return fillinDate;
	}

	public void setFillinDate(LocalDate fillinDate) {
		this.fillinDate = fillinDate;
	}

}
