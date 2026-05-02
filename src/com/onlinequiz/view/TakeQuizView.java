package com.onlinequiz.view;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;

import com.onlinequiz.controller.QuestionAnswerController;
import com.onlinequiz.model.QuestionAnswer;

/*
 * In this class ,the student participates in the quiz where he/she finds the question with the options provided,selects the option and submits.The score will be incremented if selected option and answer match
 * */
public class TakeQuizView {
	public static final Logger logger = LogManager.getLogger(UserLoginSignup.class);

	public TakeQuizView(int quizId) {
		int questionId;
		QuestionAnswer quetioanswer = null;

		Scanner sc = new Scanner(System.in);
		QuestionAnswerController qactrl = new QuestionAnswerController();
		String question;
		String option1;
		String option2;
		String option3;
		String option4;
		String answer;
		int score = 0;
		int result = 0;
		List<QuestionAnswer> list = new ArrayList();
		list = qactrl.getAllQuestions(quizId);
		for (QuestionAnswer qas : list) {
			logger.info(qas.getQuizQuestion() + "\t" + "Id :" + qas.getQuestionId());
			logger.info("1." + qas.getOption1());
			logger.info("2." + qas.getOption2());
			logger.info("3." + qas.getOption3());
			logger.info("4." + qas.getOption4());
			answer = qas.getAnswer();
			logger.info("Enter your Answer");
			String ansop = sc.next();
			if ((ansop.equalsIgnoreCase(answer))) {
				score = score + 1;
			}
		}
		logger.info("your score is : " + score);

	}

}
