package com.example.quiz.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.quiz.entity.User;

import jakarta.transaction.Transactional;

@Repository
public interface UserDao extends JpaRepository<User, String> {
	
	@Transactional
	@Modifying
	@Query(value = "INSERT IGNORE INTO user(email, name, phone, age, password) VALUES (?1, ?2, ?3, ?4, ?5)",//
			nativeQuery = true)
	public void insert(String email, String name, String phone, int age, String password);
	
	@Query(value = "SELECT COUNT(email) FROM USER WHERE email = ?1",nativeQuery = true)
	public int queryData(String email);
	
	@Query(value = "SELECT password FROM USER WHERE email = ?1",nativeQuery = true)
	public int queryPassword(String email);
	
	@Query(value = "SELECT * FROM USER WHERE email = ?1",nativeQuery = true)
	public User getByemail(String email);
	
}
