package com.example.quiz.entity;

import java.time.LocalDate;

import com.example.quiz.constant.ValidMessage;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "quiz")
public class Quiz {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int id;
	
	@NotBlank(message = ValidMessage.TITLE_ERROR)
	@Column(name = "title")
	private String title;
	
	@NotBlank(message = ValidMessage.DESCRIPTION_ERROR)
	@Column(name = "description")
	private String description;
	
	@NotNull(message = ValidMessage.START_DATE_ERROR)
	@Column(name = "start_date")
	private LocalDate startDate;
	
	@NotNull(message = ValidMessage.END_DATE_ERROR)
	@Column(name = "end_date")
	private LocalDate endDate;
	
	@Column(name = "published")
	private boolean published;

	// G&S
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public boolean isPublished() {
		return published;
	}

	public void setPublished(boolean published) {
		this.published = published;
	}
}
