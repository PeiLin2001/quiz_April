package com.example.quiz.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.quiz.entity.Questions;

import jakarta.transaction.Transactional;

@Repository
public interface QuestionsDao extends JpaRepository<Questions, Integer>{
	@Modifying
	@Transactional
	@Query(value = "INSERT INTO questions(quiz_id, question_id, question_name, "
			+ "		question_type, requires, options) "//
			+ " values(?1, ?2, ?3, ?4, ?5, ?6)", nativeQuery = true)
	public void insert(int quiz_id, int question_id, String question_name,//
			String question_type, boolean requires, String options);
	
	
	
	//getByQuizId等同於SELECT那一串
	public List<Questions> getByQuizId(int quizId);
	
	@Modifying
	@Transactional
	@Query(value= "DELETE FROM questions WHERE quiz_id IN (?1)", nativeQuery = true)
	public void delete(List<Integer> quizIds);
	
}
