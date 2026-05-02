package com.onlinequiz.view;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;

import com.onlinequiz.controller.QuizController;
import com.onlinequiz.controller.UserController;
import com.onlinequiz.model.Quiz;
import com.onlinequiz.model.User;

/*In this class,after being properly logged in,the Faculty can update,delete and view their account details.Then Faculty can also create,delete ,update and view all the created quiz.
 *   
 */
public class FacultyView {
	public static final Logger logger = LogManager.getLogger(UserLoginSignup.class);
	User user;
	Quiz quiz;

	// we create a FacultyView Constructor
	FacultyView(User user) {
		this.user = user;

		UserController usercontroller = new UserController();
		QuizController quizcontroller = new QuizController();
		int result;
		int userid = 0;
		int quizId;
		int user_role_id;
		String username;
		String useremail;
		String useraddress;
		String usermobile;
		String userpassword;
		String quizname;

		int choice;
		while (true) {

			logger.info("1. Update your details");
			logger.info("2. Delete your account");
			logger.info("3. View your details");
			logger.info("4. create Quiz");
			logger.info("5. Delete Quiz");
			logger.info("6. Update Quiz");
			logger.info("7. view all your created quizes");
			logger.info("0. Logout ");
			Scanner sc = new Scanner(System.in);
			logger.info("Enter your choice");
			choice = sc.nextInt();

			switch (choice) {

			case 1:

				// Faculty updating details with their username,email,address,mobile,password
				logger.info("Enter Username , UserEmail , userAddress ,userMobile ,Password ");
				userid = user.getUserId();
				sc.nextLine();
				username = sc.nextLine();
				useremail = sc.nextLine();
				useraddress = sc.nextLine();
				usermobile = sc.nextLine();
				userpassword = sc.nextLine();

				user_role_id = 2;
				user = new User(userid, user_role_id, username, useremail, useraddress, usermobile, userpassword);
				result = usercontroller.updateUser(user);
				if (result > 0)
					logger.info("updated your information!");
				else
					logger.info("Error in update !Try again");
				break;

			case 2:

				/*
				 * Faculty can simply delete their account from database using their respective
				 * id
				 */
				userid = user.getUserId();
				result = usercontroller.deleteUser(userid);
				if (result > 0)
					logger.info("Record deleted");
				else
					logger.info("Record not found");
				break;

			case 3:

				// faculty can view their details of their account from database
				userid = user.getUserId();
				user = usercontroller.getUserById(userid);
				logger.info("UserId=" + user.getUserId());
				logger.info("UserName=" + user.getUserName());
				logger.info("UserEmail=" + user.getUserEmail());
				logger.info("UserAddress=" + user.getUserAddress() + "\n" + "UserMobile=" + user.getUserMobile() + "\n"
						+ "UserRoleId=" + user.getUserRoleId() + "\n" + "UserPassword=" + user.getUserPassword());
				break;
			case 4:

				// faculty creating quiz with a unique quiz name
				logger.info("Enter your quiz name");
				sc.nextLine();
				quizname = sc.nextLine();
				quiz = new Quiz(0, user.getUserId(), quizname);
				result = quizcontroller.createtQuiz(quiz);

				if (result > 0) {
					logger.info("Quiz created" + "\n" + "your generated quiz id : "
							+ quizcontroller.getRecentQuiz(user.getUserId()));
					new QuestionAnswerView(quizcontroller.getRecentQuiz(user.getUserId()));
				}

				else
					logger.info("Quiz not created");

				break;
			case 5:

				// A particular quiz can be deleted by just providing the quizid by faculty
				logger.info("Enter QuizId");
				quizId = sc.nextInt();
				result = quizcontroller.deleteQuiz(quizId);
				if (result > 0)
					logger.info("Record deleted");
				else
					logger.info("Record not found");
				break;
			case 7:

				// Faculty viewing all the created quizes
				List<Quiz> list = new ArrayList<>();
				list = quizcontroller.getAllQuizes(user.getUserId());
				for (Quiz quizes : list) {
					logger.info(quizes.getQuizId() + "\t" + quizes.getQuizName() + "\t" + quizes.getUserCreatedId());
				}
				break;
			case 6:

				// faculty updating the existing quiz
				logger.info("1.update Quiz name" + "\n" + "2.update quiz questions");
				int option = sc.nextInt();
				if (option == 1) {
					logger.info("Enter quiz Id");
					quizId = sc.nextInt();
					logger.info("Enter quiz name");
					sc.nextLine();
					quizname = sc.nextLine();
					quiz = new Quiz(quizId, user.getUserId(), quizname);
					result = quizcontroller.updateQuiz(quiz);
					if (result > 0)
						logger.info("Record updated");
					else
						logger.info("Record not found");

				} else if (option == 2) {
					logger.info("Enter quiz Id");
					quizId = sc.nextInt();
					new UpdateQuizView(quizId);
				}
				break;

			case 0:
				System.exit(0);

			}
		}
	}
}
