package com.onlinequiz.service.QA;

import java.util.List;

import com.onlinequiz.model.QuestionAnswer;

public interface QuestionAnswerCrudOperations {
      int addQuestion(QuestionAnswer qa);
      int updateQusetion(QuestionAnswer qa);
      int deletQuestion(int id);
      List<QuestionAnswer> getAllQuestions(int id);
      QuestionAnswer getQuestionById(int id);
      
}
