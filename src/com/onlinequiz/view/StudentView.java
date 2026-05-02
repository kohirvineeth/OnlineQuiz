package com.onlinequiz.view;

import java.util.Scanner;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;

import com.onlinequiz.controller.UserController;
import com.onlinequiz.model.User;

/*In this class,after being properly logged in,the Student can update,delete and view their account details.Later the student takes the quiz provided by the faculty
 * 
 */
public class StudentView {
	public static final Logger logger = LogManager.getLogger(UserLoginSignup.class);
	User user;

	public StudentView(User user) {
		this.user = user;
		UserController usercontroller = new UserController();
		int result;
		int userid = 0;
		int user_role_id;
		String username;
		String useremail;
		String useraddress;
		String usermobile;
		String userpassword;
		int choice;
		while (true) {

			logger.info("1. Update your details");
			logger.info("2. Delete your account");
			logger.info("3. View your details");
			logger.info("4. Take Quiz");
			logger.info("0. Logout ");
			Scanner sc = new Scanner(System.in);
			logger.info("Enter your choice");
			choice = sc.nextInt();

			switch (choice) {

			case 1:

				/*
				 * A student can update the details by providing
				 * name,email,address,mobile,password
				 */

				logger.info("Enter Username , UserEmail , userAddress ,userMobile ,Password ");
				userid = user.getUserId();
				sc.nextLine();
				username = sc.nextLine();
				useremail = sc.nextLine();
				useraddress = sc.nextLine();
				usermobile = sc.nextLine();
				userpassword = sc.nextLine();

				user_role_id = 1;
				user = new User(userid, user_role_id, username, useremail, useraddress, usermobile, userpassword);
				result = usercontroller.updateUser(user);
				if (result > 0)
					logger.info("Record updated");
				else
					logger.info("Record not found");
				break;

			case 2:
				// A particular student can delete the account with a unique userid

				userid = user.getUserId();
				result = usercontroller.deleteUser(userid);
				if (result > 0)
					logger.info("Record deleted");
				else
					logger.info("Record not found");
				break;

			case 3:

				// Account Details of a student can be viewed with userId
				logger.info("Enter UserId");
				userid = user.getUserId();
				user = usercontroller.getUserById(userid);
				logger.info("UserId=" + user.getUserId());
				logger.info("UserName=" + user.getUserName());
				logger.info("UserEmail=" + user.getUserEmail());
				logger.info("UserAddress=" + user.getUserAddress() + "\n" + "UserMobile=" + user.getUserMobile() + "\n"
						+ "UserRoleId=" + user.getUserRoleId() + "\n" + "UserPassword=" + user.getUserPassword());
				break;
			case 4:

				/*
				 * to participate in the quiz the student is required to enter the quizid given
				 * by faculty
				 */
				logger.info("Enter your quiz Id given by faculty :");
				int quizId = sc.nextInt();
				new TakeQuizView(quizId);
				break;
			case 0:
				System.exit(0);

			}
		}
	}
}
