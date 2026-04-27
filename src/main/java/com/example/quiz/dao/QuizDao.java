package com.example.quiz.dao;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.quiz.entity.Quiz;

import jakarta.transaction.Transactional;

@Repository
public interface QuizDao extends JpaRepository<Quiz, Integer>{
	
	@Modifying
	@Transactional
	@Query(value = "INSERT INTO quiz(title, description, start_date, end_date, published) "//
			+ " values(?1, ?2, ?3, ?4, ?5)", nativeQuery = true)
	public void insert(String title, String description, LocalDate startDate, LocalDate endDate, boolean published);
	
	@Query(value = "SELECT max(id) FROM quiz", nativeQuery = true)
	public int getMaxId();
	

	@Modifying
	@Transactional
	@Query(value = "UPDATE quiz SET title = ?2, description = ?3, start_date = ?4, "//
			+ "end_date = ?5, published = ?6 WHERE id = ?1",nativeQuery = true)
	public int update(int id, String title, String description, LocalDate startDate, LocalDate endDate, boolean published);
	
	
	@Query(value = "SELECT * FROM quiz", nativeQuery = true)
	public List<Quiz> getAll();
	
	@Query(value = "SELECT * FROM quiz WHERE published = 1", nativeQuery = true)
	public List<Quiz> getAllPublished();
	
	@Modifying
	@Transactional
	@Query(value= "DELETE FROM quiz WHERE id IN (?1)", nativeQuery = true)
	public void delete(List<Integer> quizIds);
	
	@Query(value = "SELECT * FROM quiz WHERE id = ?", nativeQuery = true)
	public Quiz getById(int id);

	@Query(value = "SELECT * FROM quiz WHERE id = ?1 AND start_date <= ?2 AND end_date >= ?2" //
			+ " AND published = 1", nativeQuery = true)
	public Quiz getPublishedQuiz(int id, LocalDate today);
	
	
	@Query(value = "SELECT * FROM quiz WHERE id = ?1 AND start_date >= ?2 " //
			+ "AND published = 1", nativeQuery = true)
	public Quiz getPublishedQuizAfter(int id, LocalDate date);
	
}
