package com.example.quiz.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.quiz.request.UserAddInfoReq;
import com.example.quiz.response.BasicResponse;
import com.example.quiz.service.UserService;

@RestController
@CrossOrigin
@RequestMapping("/user")
public class UserController {
	@Autowired
	private UserService userService;
	
	@PostMapping(value = "/register") // 這個斜線一定要有，不然會變成 userregister
	public BasicResponse addInfo(@RequestBody UserAddInfoReq req) {
		return userService.addInfo(req.getEmail(), req.getName(), req.getPhone(), req.getAge(), req.getPassword());
	}
	
	@GetMapping(value = "/login")
	public BasicResponse login(@RequestParam("email") String email) {
		return userService.login(email);
	}
}
