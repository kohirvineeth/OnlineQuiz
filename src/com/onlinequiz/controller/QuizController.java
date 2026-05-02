package com.onlinequiz.controller;

import java.util.List;

import com.onlinequiz.model.Quiz;
import com.onlinequiz.service.quiz.QuizService;

public class QuizController {

	QuizService quizservice;
	public QuizController()
	{
		quizservice=new QuizService();
	}
	public int createtQuiz(Quiz quiz)
	{
		return quizservice.createtQuiz(quiz);
		
	}
	public int updateQuiz(Quiz quiz)
	{
		return quizservice.updateQuiz(quiz);
		
	}
	public int deleteQuiz(int id)
	{
		return quizservice.deleteQuiz(id);
		
	}
	public Quiz getQuizById(int id)
	{
		return quizservice.getQuizById(id);
		
	}
	public List<Quiz> getAllQuizes(int id)
	{
		return quizservice.getAllQuizes(id);
		
	}
	public int getRecentQuiz(int id)
	{
		return quizservice.getRecentQuiz(id);
	}
}
