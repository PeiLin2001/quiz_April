package com.example.quiz.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.example.quiz.constant.ReplyMessage;
import com.example.quiz.dao.UserDao;
import com.example.quiz.response.BasicResponse;

@Service
public class UserService {
	
	// Check the parameter
	public BasicResponse checkParam(String email, String name, String phone, int age, String password)
	{
		if (!StringUtils.hasText(email))
		{
			return new BasicResponse(ReplyMessage.PARAM_EMAIL_ERROR.getCode(),//
					ReplyMessage.PARAM_EMAIL_ERROR.getMessage());
		}
		if (!StringUtils.hasText(name))
		{
			return new BasicResponse(ReplyMessage.PARAM_NAME_ERROR.getCode(),//
					ReplyMessage.PARAM_NAME_ERROR.getMessage());
		}
		if (!StringUtils.hasText(password))
		{
			return new BasicResponse(ReplyMessage.PARAM_PWD_ERROR.getCode(),//
					ReplyMessage.PARAM_PWD_ERROR.getMessage());
		}
		
		if (age < 0)
		{
			return new BasicResponse(ReplyMessage.PARAM_AGE_ERROR.getCode(),//
					ReplyMessage.PARAM_AGE_ERROR.getMessage());
		}
		return null;
	}
	
	// check email only
	public BasicResponse checkParam(String email) {
		if (!StringUtils.hasText(email))
		{
			return new BasicResponse(ReplyMessage.PARAM_EMAIL_ERROR.getCode(),//
					ReplyMessage.PARAM_EMAIL_ERROR.getMessage());
		}
		return null;
	}
	
	
	@Autowired
	private UserDao userDao;
	
	// Function 1 : Add new information to DB
	public BasicResponse addInfo(String email, String name, String phone, int age, String password) 
	{
		// check the parameter
		BasicResponse checkRes = checkParam(email, name, phone, age, password);
		if (checkRes != null)
		{
			return checkRes;
		}
		
		// Add the information
		userDao.insert(email, name, phone, age, password);
		
		// return statement
		return new BasicResponse(ReplyMessage.SUCCESS.getCode(), ReplyMessage.SUCCESS.getMessage());
	} // The end of addInfo
	
	// Function 2 
	public BasicResponse login(String email)
	{
		// check the parameter
		BasicResponse checkRes = checkParam(email);
		if (checkRes != null)
		{
			return checkRes;
		}
		
		if (userDao.queryData(email) != 1)
		{
			return new BasicResponse(ReplyMessage.PARAM_NOT_FOUND.getCode(),//
					ReplyMessage.PARAM_NOT_FOUND.getMessage());
		}
		
		return new BasicResponse(ReplyMessage.SUCCESS.getCode(), ReplyMessage.SUCCESS.getMessage());
	}
}
