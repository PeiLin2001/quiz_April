package com.example.quiz.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.quiz.entity.Fillin;
import com.example.quiz.entity.FillinId;

public interface FillinDao extends JpaRepository<Fillin, FillinId>{
	
	// 用ID去撈 所以預設會有多筆 所以回傳直是LIST
	@Query(value="SELECT * FROM fillin WHERE quiz_id = ?1", nativeQuery = true)
	public List<Fillin> getByQuizId(int quizId);
	
}
