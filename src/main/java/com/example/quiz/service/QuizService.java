package com.example.quiz.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.example.quiz.constant.ReplyMessage;
import com.example.quiz.constant.Type;
import com.example.quiz.dao.QuestionsDao;
import com.example.quiz.dao.QuizDao;
import com.example.quiz.entity.Questions;
import com.example.quiz.entity.Quiz;
import com.example.quiz.request.CreateQuizReq;
import com.example.quiz.request.UpdateQuizReq;
import com.example.quiz.response.BasicResponse;
import com.example.quiz.response.GetQuizListRes;
import com.example.quiz.response.GetQuestionListRes;
import com.example.quiz.vo.QuestionVo;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.transaction.Transactional;

@Service
public class QuizService {
	//物件字串轉換工具
	private ObjectMapper mapper = new ObjectMapper();
	
	@Autowired
	private QuizDao quizDao;
	
	@Autowired
	private QuestionsDao questionsDao;
	
	/* 一個方法中若有使用到多個 Dao 或是同一個 Dao 有呼叫多次去對資料作變更(新增、修改、刪除)，
	 * 必須要用@Transactional，因為這些 Dao 的操作，都屬於同一次的操作，因此資料的變更要嘛全部成功，
	 * 不然就全部都不成功，回溯到尚未變更之前*/
	@Transactional
	public BasicResponse create(CreateQuizReq req) {
		Quiz quiz = req.getQuiz();
		List<QuestionVo> QuestionVoList = req.getQuestionVoList();
		BasicResponse checkRes = checkDateAndType(quiz, QuestionVoList);
		if(checkRes != null)
		{
			return checkRes;
		}
		
		if(quizDao.getPublishedQuizAfter(quiz.getId(), LocalDate.now()) != null) {
			return new BasicResponse(ReplyMessage.QUIZ_UPDATE_NOT_ALLOWED.getCode(), ReplyMessage.QUIZ_UPDATE_NOT_ALLOWED.getMessage());
		}
		
		// 儲存 Quiz : id 是流水號，不用帶
		quizDao.insert(quiz.getTitle(), quiz.getDescription(), quiz.getStartDate(),//
				quiz.getEndDate(), quiz.isPublished());
		// 取得 quiz 最新的 id 編號
		int quizId = quizDao.getMaxId();
//		Quiz savedQuiz = quizDao.save(quiz);
//		int quizId = savedQuiz.getId();
		
		// 把List<String>轉換成String，因為MySQL沒有List
		for(QuestionVo vo : QuestionVoList) {
			try {
				String options = mapper.writeValueAsString(vo.getOptionsList());
				//存question
				questionsDao.insert(quizId, vo.getQuestionId(), vo.getQuestion_name(), vo.getType(), vo.isRequired(), options);
			} catch (Exception e) {
				return new BasicResponse(ReplyMessage.OPTIONS_PARSER_ERROR.getCode(), ReplyMessage.OPTIONS_PARSER_ERROR.getMessage());
			}
		}
		return new BasicResponse(ReplyMessage.SUCCESS.getCode(), ReplyMessage.SUCCESS.getMessage());
	} // The end of Create
	
	// Check Date and type
	private BasicResponse checkDateAndType(Quiz quiz, List<QuestionVo> QuestionVoList) {
		//截止日
		if(quiz.getStartDate().isAfter(quiz.getEndDate()))
		{
			return new BasicResponse(ReplyMessage.END_DATE_ERROR.getCode(), ReplyMessage.END_DATE_ERROR.getMessage());
		}
		
		//起始日期只能是今天以後
		if(quiz.getStartDate().isBefore(LocalDate.now()))
		{
			return new BasicResponse(ReplyMessage.START_DATE_ERROR.getCode(), ReplyMessage.START_DATE_ERROR.getMessage());
		}
		
		//判斷TYPE是否為定義的種類
		for(QuestionVo vo : QuestionVoList) {
			if(Type.check(vo.getType()) == false) {
				return new BasicResponse(ReplyMessage.TYPE_ERROR.getCode(), ReplyMessage.TYPE_ERROR.getMessage());
			}
			
			// 選擇題的情況下，一定要有選項，且選項不為null或空
			if(Type.isChoice(vo.getType()) && CollectionUtils.isEmpty(vo.getOptionsList()))
			{
				return new BasicResponse(ReplyMessage.OPTIONS_IS_EMPTY.getCode(), ReplyMessage.OPTIONS_IS_EMPTY.getMessage());
			}
		}
		return null;
	} // The end of check date and type
	
	public BasicResponse update(UpdateQuizReq req) {
		Quiz quiz = req.getQuiz();
		List<QuestionVo> QuestionVoList = req.getQuestionVoList();
		
		// Check if id value of Quiz is invalid
		if (quiz.getId() <= 0)
		{
			return new BasicResponse(ReplyMessage.QUIZ_ID_ERROR.getCode(), ReplyMessage.QUIZ_ID_ERROR.getMessage());
		}
		
		// Check quizId of QuestionVo (確認前端沒有亂寫資料)
		for(QuestionVo vo : QuestionVoList) {
			if(vo.getQuizId() != quiz.getId())
			{
				return new BasicResponse(ReplyMessage.QUIZ_ID_MISMATCH.getCode(), //
						ReplyMessage.QUIZ_ID_MISMATCH.getMessage());
			}
		}
		
		// Check D&T
		BasicResponse checkRes = checkDateAndType(quiz, QuestionVoList);
		if(checkRes != null)
		{
			return checkRes;
		}
		
		// 更新 Quiz
		quizDao.update(quiz.getId(),quiz.getTitle(), quiz.getDescription(), quiz.getStartDate(),//
				quiz.getEndDate(), quiz.isPublished());
		
		// 更新 Question : 刪掉原本quiz的所有Question，再把更新後的資料重新傳回去
		List<Integer> idList = new ArrayList<>();
		idList.add(quiz.getId());
		questionsDao.delete(idList);
//		questionsDao.delete(new ArrayList<> (quiz.getId()));
		for(QuestionVo vo : QuestionVoList) {
			try {
				String options = mapper.writeValueAsString(vo.getOptionsList());
				//存question
				questionsDao.insert(quiz.getId(), vo.getQuestionId(), vo.getQuestion_name(), vo.getType(), vo.isRequired(), options);
			} catch (Exception e) {
				return new BasicResponse(ReplyMessage.OPTIONS_PARSER_ERROR.getCode(), ReplyMessage.OPTIONS_PARSER_ERROR.getMessage());
			}
		}
		
		return new BasicResponse(ReplyMessage.SUCCESS.getCode(), ReplyMessage.SUCCESS.getMessage());
	}
	
	//Get List
	public GetQuizListRes getList(boolean isFrontEnd) {
		// 如果是前台(使用者端)的情況下:
		if(isFrontEnd) {
			return new GetQuizListRes(ReplyMessage.SUCCESS.getCode(),//
					ReplyMessage.SUCCESS.getMessage(), quizDao.getAllPublished());
		}
		// 後台(管理者)的情況下
		return new GetQuizListRes(ReplyMessage.SUCCESS.getCode(),//
				ReplyMessage.SUCCESS.getMessage(), quizDao.getAll());
	}// the end of getList
	
	//Get questions by quiz id
	public GetQuestionListRes getQuestionsByQuizId(int quizId) {
		// check parameter
		if(quizId <= 0)
		{
			return new GetQuestionListRes(ReplyMessage.QUIZ_ID_ERROR.getCode(), ReplyMessage.QUIZ_ID_ERROR.getMessage());
		}
		List<Questions> questionList = questionsDao.getByQuizId(quizId);
		List<QuestionVo> voList = new ArrayList<>();
		
		for(Questions item : questionList) {
			//把 Question 的字串 options 轉換回 List<String>
			// 字串轉回 List 用 read
			try {
//				List<String> optionsList = mapper.readValue(item.getOptions(), new TypeReference<>() {
//				});
				
				List<String> optionsList = null; // 預設為 null
	            
	            // 關鍵修改：只有當 options 不為 null 且不是空字串時才進行轉換
	            if (item.getOptions() != null && !item.getOptions().isEmpty()) {
	                optionsList = mapper.readValue(item.getOptions(), new TypeReference<List<String>>() {});
	            } else {
	                // 如果是簡答題 (NULL)，可以給它一個空的 ArrayList 避免前端報錯
	                optionsList = new ArrayList<>();
	            }
				//把Question轉換成QuestionVo
				QuestionVo vo = new QuestionVo(quizId, item.getQuestion_id(), item.getQuestion_name(), item.getType(), item.getOptions(), item.isRequired(), optionsList);
				// 把轉換後的每個VO新增到voList
				voList.add(vo);
				
			}catch(Exception e) {
				return new GetQuestionListRes(ReplyMessage.OPTIONS_PARSER_ERROR.getCode(), ReplyMessage.OPTIONS_PARSER_ERROR.getMessage());
			}
		}
		return new GetQuestionListRes(ReplyMessage.SUCCESS.getCode(), ReplyMessage.SUCCESS.getMessage(), voList);
	} // The end of getQuestion
	
	// delete quiz
	@Transactional
	public BasicResponse delete(List<Integer> quizList) {
		quizDao.delete(quizList);
		questionsDao.delete(quizList);
		
		return new BasicResponse(ReplyMessage.SUCCESS.getCode(), //
				ReplyMessage.SUCCESS.getMessage());
	}
	
}
