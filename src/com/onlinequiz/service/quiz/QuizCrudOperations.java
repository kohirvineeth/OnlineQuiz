package com.onlinequiz.service.quiz;

import java.util.List;

import com.onlinequiz.model.Quiz;

public interface QuizCrudOperations {
	int createtQuiz(Quiz quiz);
	   int updateQuiz(Quiz quiz);
	   int deleteQuiz(int id);
	   List<Quiz> getAllQuizes(int id);
	   Quiz getQuizById(int id);
	   int getRecentQuiz(int id);
	
}
