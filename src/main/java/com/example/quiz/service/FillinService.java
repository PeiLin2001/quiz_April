package com.example.quiz.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.quiz.constant.ReplyMessage;
import com.example.quiz.constant.Type;
import com.example.quiz.dao.FillinDao;
import com.example.quiz.dao.QuestionsDao;
import com.example.quiz.dao.QuizDao;
import com.example.quiz.dao.UserDao;
import com.example.quiz.entity.Fillin;
import com.example.quiz.entity.Questions;
import com.example.quiz.entity.User;
import com.example.quiz.request.FillinReq;
import com.example.quiz.response.BasicResponse;
import com.example.quiz.response.FeedbackRes;
import com.example.quiz.response.StatisticsRes;
import com.example.quiz.vo.AnswersVo;
import com.example.quiz.vo.FeedbackVo;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.transaction.Transactional;

@Service
public class FillinService {
	//物件&JSON字串轉換工具
	private ObjectMapper mapper = new ObjectMapper();
	
	@Autowired
	private QuizDao quizDao;
	
	@Autowired
	private UserDao userDao;
	
	@Autowired
	private QuestionsDao questionDao;
	
	@Autowired
	private FillinDao fillinDao;

	@Transactional
	public BasicResponse fillin(FillinReq req) {
		int quizId = req.getQuizId();
		
		// Check if today is between the start date and the end date.
		LocalDate today = LocalDate.now();
//		Quiz quiz = quizDao.getPublishedQuiz(quizId, today);
		
		// Check if the quiz isn't exist
		if(quizDao.getPublishedQuiz(quizId, today) == null) {
			return new BasicResponse(ReplyMessage.QUIZ_NOT_FOUND.getCode(), ReplyMessage.QUIZ_NOT_FOUND.getMessage());
		}
		
		// Transfer the AnswersVo to map
		// 多重迴圈時請善用map!
//		另一種寫法:
//		Lambda 表達式: List 轉成 Map
//		Map<Integer, List<String>> voMap = req.getAnswersVoList().stream() .collect(Collectors.toMap( AnswersVo::getQuestionId, // Key: Question ID AnswersVo::getAnswersList // Value: 答案列表 )); 
		Map<Integer, List<String>> voMap = new HashMap<>(); // Integer: 題號； List<String>: 答案
		for(AnswersVo answersVo : req.getAnswersVoList()) {
			voMap.put(answersVo.getQuestionId(), answersVo.getAnswerList());
		}

		List<Questions> questionList = questionDao.getByQuizId(quizId);
		for(Questions question : questionList) {
			// check if it is required but without answer
			if (question.isRequired() && !voMap.containsKey(question.getQuestion_id())){
				return new BasicResponse(ReplyMessage.ANSWERS_IS_REQUIRED.getCode(), ReplyMessage.ANSWERS_IS_REQUIRED.getMessage());
			}
			
			// Check if it is a single choice but has multiple answers
			List<String> answerList = voMap.get(question.getQuestion_id());
				// 如果使用者「沒填這題」： voMap.get(題號) → 會是 null，那 answerList.size() 會直接炸 NullPointerException
			if (answerList == null) {
			    answerList = new ArrayList<>(); // 如果沒填答案，就給我一個『空的答案集合』，而不是 null。假設你不處理：如果沒填 → answerList = null
			} // 也可用 Collections.emptyList() 或是 
			// List<String> answerList = voMap.getOrDefault(
		    // 		question.getQuestion_id(),
		    // 		Collections.emptyList()
			// );
			// 能用空集合，就不要用 null
			
			if (Type.isSingleType(question.getType()) &&
					answerList.size() > 1) {
					return new BasicResponse(ReplyMessage.ONLY_ONE_ANSWER_ALLOWED.getCode(), ReplyMessage.ONLY_ONE_ANSWER_ALLOWED.getMessage());
			}
			
			// Check if answer and option mismatch
			/* 檢查是選擇類型，答案跟選項要符合 --> 拿答案來跟選項比對*/
			if (question.getOptions() != null && !question.getOptions().isEmpty()) { // 簡答題沒有 options，跳過驗證
				
				try {
					/* 1. 先把 Question 中的 options 字串轉換成 List<String>， 因為寫進 DB 的字串值
					 * 就是由 List<String> 轉換來的*/
					List<String> optionsList = mapper.readValue(question.getOptions(), new TypeReference<>(){
					});
					// 2. 拿答案來跟選項比對
					if(!optionsList.containsAll(answerList)) { // 大集合contains(小集合)
						return new BasicResponse(ReplyMessage.OPTIONS_ANSWER_MISMATCH.getCode(), ReplyMessage.OPTIONS_ANSWER_MISMATCH.getMessage());
					}
					
				} catch (Exception e) {
					e.printStackTrace();
					return new BasicResponse(ReplyMessage.OPTIONS_PARSER_ERROR.getCode(), ReplyMessage.OPTIONS_PARSER_ERROR.getMessage());
				}
				
			}
			
		}
		
		// 將資料寫入DB : 不寫Dao語法，改用spring data jpa 內建的 .save() --> 更簡潔，適用於新增與更新。
		// 也可以先蒐集Fillin的List再saveAll()
		for(AnswersVo vo : req.getAnswersVoList()) {
			try {
				// 先把VO中的List<String>轉成字串，因為SQL只能存String
				String str = mapper.writeValueAsString(vo.getAnswerList());
				Fillin fillin = new Fillin(quizId, vo.getQuestionId(), req.getEmail(), str, today);
				fillinDao.save(fillin);
			} catch (Exception e) {
				// TODO: handle exception
				return new BasicResponse(ReplyMessage.ANSWERS_PARSER_ERROR.getCode(), ReplyMessage.ANSWERS_PARSER_ERROR.getMessage());
			}
		}
		
		return new BasicResponse(ReplyMessage.SUCCESS.getCode(), ReplyMessage.SUCCESS.getMessage());
	} // The end of fillin
	
	//feedback 
	public FeedbackRes feedback(int quizId){
		// Check the parameter
		if(quizId <= 0) {
			return new FeedbackRes(ReplyMessage.QUIZ_ID_ERROR.getCode(), ReplyMessage.QUIZ_ID_ERROR.getMessage());
		}
		List<Fillin> fillinList = fillinDao.getByQuizId(quizId);
		// Conver to map
		// 將Email和每個使用者對同一張問卷所有填答轉成Map
		Map<String, List<AnswersVo>> map = new HashMap<>();
		Map<String, LocalDate> dateMap = new HashMap<>();
		
		for(Fillin fillin: fillinList) {
			// 把answers字串轉成List<String>
			if (fillin.getAnswers() != null ) {
				
				try {
					List<AnswersVo> answersVoList = new ArrayList<>();
					List<String> answersList = mapper.readValue(fillin.getAnswers(), new TypeReference<>() {});
					AnswersVo vo = new AnswersVo(fillin.getQuestionId(), answersList);
					
					/* 查看 map 的 key(email) 是否已存在，若不檢查，迴圈每次新的一run 時，
					 * answersVoList 都是新的(空的)，等執行到 map.put() 方法時，因為 map 對相同的 key 值，
					 * 其對應的 value 會後蓋前，所以要把已存在的 key 對應的 answersVoList 取出後再把新的
					 * answersVo 加入到裡面 */
					// 查看Map的key(email)是否已存在
					if(map.containsKey(fillin.getEmail()))
					{
						// email已存在，取出已經儲存的answerVoList
						// email不存在，使用上面new出來的新的answerVoList
						answersVoList = map.get(fillin.getEmail());
					}
					
					// 若map不存在(這個使用者的email還沒put到新map)不存在則產生新的answersVoList
					answersVoList.add(vo);
					map.put(fillin.getEmail(), answersVoList);
					// 紀錄填寫日期給後續使用
					dateMap.put(fillin.getEmail(), fillin.getFillinDate());
				} catch (Exception e) {
					// TODO: handle exception
					return new FeedbackRes(ReplyMessage.ANSWERS_PARSER_ERROR.getCode(), ReplyMessage.ANSWERS_PARSER_ERROR.getMessage());
				}
				
			}
			
		}
		
		// fillin裡面只有email，所以要取user資訊
		List<FeedbackVo> feedbackVoList = new ArrayList<>();
		/* 遍歷對象不是 fillinList 而是 Map<String, List<AnswersVo>> map，兩者的差異在於
		 * map 已經是整理過後的資料 */
		for(String email: map.keySet()) {
			User user = userDao.getByemail(email);
			FeedbackVo vo = new FeedbackVo(user, map.get(email), dateMap.get(email));
			feedbackVoList.add(vo);
		}
		return new FeedbackRes(ReplyMessage.SUCCESS.getCode(), ReplyMessage.SUCCESS.getMessage(),//
				quizId, feedbackVoList);
	} // The end of feedback
	
	public StatisticsRes statistics(int quizId) {
	    if (quizId <= 0) {
	        return new StatisticsRes(ReplyMessage.QUIZ_ID_ERROR.getCode(), ReplyMessage.QUIZ_ID_ERROR.getMessage());
	    }

	    List<Fillin> fillinList = fillinDao.getByQuizId(quizId);
	    
	    // Map<問題ID, 該問題收到的所有答案彙整>
	    Map<Integer, List<String>> map = new HashMap<>();

	    for (Fillin fillin : fillinList) {
	        if (fillin.getAnswers() != null) {
	            try {
	                // 1. 解析當前這一筆填答的 JSON 字串為 List
	                List<String> currentAnswers = mapper.readValue(fillin.getAnswers(), new TypeReference<List<String>>() {});

	                // 2. 取得該問題已存在的答案清單，若無則建立新的
	                List<String> allAnswersForThisQuestion = map.getOrDefault(fillin.getQuestionId(), new ArrayList<>());
	                
	                // 3. 將當前答案「全部」加入總清單中
	                allAnswersForThisQuestion.addAll(currentAnswers);
	                
	                // 4. 放回 Map
	                map.put(fillin.getQuestionId(), allAnswersForThisQuestion);
	                
	            } catch (Exception e) {
	                e.printStackTrace(); // 列印錯誤紀錄以便除錯
	                return new StatisticsRes(ReplyMessage.ANSWERS_PARSER_ERROR.getCode(), ReplyMessage.ANSWERS_PARSER_ERROR.getMessage());
	            }
	        }
	    }

	    // 封裝成前端需要的格式
	    List<AnswersVo> answersVoList = new ArrayList<>();
	    for (Map.Entry<Integer, List<String>> entry : map.entrySet()) {
	        answersVoList.add(new AnswersVo(entry.getKey(), entry.getValue()));
	    }

	    // 注意：最後要記得把 answersVoList 放進 Response 物件中回傳
	    return new StatisticsRes(ReplyMessage.SUCCESS.getCode(), ReplyMessage.SUCCESS.getMessage(), answersVoList);
	}
}
