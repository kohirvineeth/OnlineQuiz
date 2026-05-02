package com.onlinequiz.view;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;

import com.onlinequiz.controller.QuestionAnswerController;
import com.onlinequiz.model.QuestionAnswer;

/* In this class, a faculty can update the existing quiz and then provide the new question with 4 options and answer
 * */
public class UpdateQuizView {
	public static final Logger logger = LogManager.getLogger(UserLoginSignup.class);
	int questionId;

	public UpdateQuizView(int quizId) {
		QuestionAnswer quetioanswer = null;

		Scanner sc = new Scanner(System.in);
		QuestionAnswerController qactrl = new QuestionAnswerController();
		String question;
		String option1;
		String option2;
		String option3;
		String option4;
		String answer;
		int result = 0;
		List<QuestionAnswer> list = new ArrayList();
		list = qactrl.getAllQuestions(quizId);
		for (QuestionAnswer qas : list) {
			logger.info(qas.getQuizQuestion() + "\t" + "Id :" + qas.getQuestionId());
			logger.info(qas.getOption1());
			logger.info(qas.getOption2());
			logger.info(qas.getOption3());
			logger.info(qas.getOption4());
			logger.info(qas.getAnswer());
		}
		logger.info("Enter Id of the question");
		questionId = sc.nextInt();
		logger.info("Eneter Question and options ");
		sc.nextLine();
		question = sc.nextLine();
		option1 = sc.nextLine();
		option2 = sc.nextLine();
		option3 = sc.nextLine();
		option4 = sc.nextLine();
		answer = sc.nextLine();
		result = qactrl.updateQusetion(
				new QuestionAnswer(quizId, questionId, question, option1, option2, option3, option4, answer));
		if (result > 0) {
			logger.info("update successfull");
		} else
			logger.info("update Unsuccessfull");
	}
}
