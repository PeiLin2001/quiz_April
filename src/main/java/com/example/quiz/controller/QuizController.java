package com.example.quiz.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.quiz.request.CreateQuizReq;
import com.example.quiz.request.UpdateQuizReq;
import com.example.quiz.response.BasicResponse;
import com.example.quiz.response.GetQuestionListRes;
import com.example.quiz.response.GetQuizListRes;
import com.example.quiz.service.QuizService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin
public class QuizController {
	
	@Autowired
	private QuizService quizService;
	
	@PostMapping("quiz/create")
	public BasicResponse create(@Valid @RequestBody CreateQuizReq req) {
		return quizService.create(req);
	}
	
	@PostMapping("quiz/update")
	public BasicResponse update(@Valid @RequestBody UpdateQuizReq req) {
		return quizService.update(req);
	}
	
	@GetMapping("quiz/get_quiz_list")
	public GetQuizListRes getList(@RequestParam("isFrontend") boolean isFrontEnd) {
		return quizService.getList(isFrontEnd);
	}
	
	@GetMapping("quiz/get_question_list")
	public GetQuestionListRes getQuestionsByQuizId(@RequestParam("quizId") int quizId) {
		return quizService.getQuestionsByQuizId(quizId);
	}
	
	@GetMapping("quiz/delete")
	public BasicResponse delete(@RequestParam("quizId") List<Integer> quizList) {
		return quizService.delete(quizList);
	}
}
