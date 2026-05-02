package com.onlinequiz.view;

import java.util.Scanner;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;

import com.onlinequiz.controller.QuestionAnswerController;
import com.onlinequiz.model.QuestionAnswer;

/* In this class,a faculty creates quiz questions by providing 4 options with a
correct answer
*/
public class QuestionAnswerView {
	public static final Logger logger = LogManager.getLogger(UserLoginSignup.class);
	int noq;
	QuestionAnswerController qactrl = new QuestionAnswerController();
	String question;
	String option1;
	String option2;
	String option3;
	String option4;
	String answer;
	int result = 0;

	public QuestionAnswerView(int quizId) {

		Scanner sc = new Scanner(System.in);
		logger.info("Eneter number of Questions :");
		noq = sc.nextInt();
		sc.nextLine();

		for (int i = 0; i < noq; i++) {
			result = 0;

			logger.info("Enter your " + (i + 1) + " question");

			question = sc.nextLine();
			logger.info("Enter option1 : ");
			option1 = sc.nextLine();
			logger.info("Enter option2 : ");
			option2 = sc.nextLine();
			logger.info("Enter option3 : ");
			option3 = sc.nextLine();
			logger.info("Enter option4 : ");
			option4 = sc.nextLine();
			logger.info("Enter answer : ");
			answer = sc.nextLine();
			logger.info(quizId + question + option1 + option2 + option3 + option4 + answer);
			QuestionAnswer qa = new QuestionAnswer(quizId, 0, question, option1, option2, option3, option4, answer);
			result = qactrl.addQuestion(qa);
			if (result > 0)
				logger.info("updated your information!");
			else
				logger.info("Error in update !Try again");

		}
	}
}
