package com.onlinequiz.controller;

import java.util.List;

import com.onlinequiz.model.QuestionAnswer;
import com.onlinequiz.service.QA.QuestionAnswerService;

public class QuestionAnswerController {
	QuestionAnswerService qaService;
	public QuestionAnswerController()
	{
		qaService=new QuestionAnswerService();
	}
	
	public int addQuestion(QuestionAnswer qa)
	{
		return qaService.addQuestion(qa);
	}
	public int updateQusetion(QuestionAnswer qa) 
	{
		return qaService.updateQusetion(qa);
	}
	public int deletQuestion(int id)
	{
		return qaService.deletQuestion(id);
	}
	public List<QuestionAnswer> getAllQuestions(int id) 
	{
		return qaService.getAllQuestions(id);
	}
	

}
