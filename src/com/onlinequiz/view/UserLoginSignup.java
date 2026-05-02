package com.onlinequiz.view;

import java.util.Scanner;

import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;

import com.onlinequiz.controller.UserController;
import com.onlinequiz.model.User;

/* In this class, the faculty ,student and Admin and are supposed to signup and then login to perform their functionalities.For signup they are asked to enter name,mail,address,mobile,password
 * */
public class UserLoginSignup {
	public static final Logger logger = LogManager.getLogger(UserLoginSignup.class);

	public static void main(String[] args) {

		BasicConfigurator.configure();
		User user = null;
		UserController usercontroller = new UserController();
		logger.info("1.Login" + "\n" + "2.Signup ");
		int result;
		int userid = 0;
		int user_role_id;
		String username;
		String useremail;
		String useraddress;
		String usermobile;
		String userpassword;
		String email;
		String password;
		int choice;
		Scanner scan = new Scanner(System.in);
		choice = scan.nextInt();

		switch (choice) {
		case 1:
			logger.info("Enter your email :");
			scan.nextLine();
			email = scan.nextLine();
			logger.info("Enter your password :");
			password = scan.nextLine();
			user = usercontroller.loginUser(email, password);
			if (user == null)
				logger.info("Bad credentials");
			else if (user.getUserRoleId() == 1) {
				logger.info("Student Login successfull");
				new StudentView(user);
			} else if (user.getUserRoleId() == 2) {
				logger.info("Faculty Login successfull");
				new FacultyView(user);
			} else if (user.getUserRoleId() == 0) {
				logger.info("Admin Login successfull");
				new AdminView(user);
			}
			break;
		case 2:
			logger.info("Enter Username , UserEmail , userAddress ,userMobile ,Password");
			scan.nextLine();
			username = scan.nextLine();
			useremail = scan.nextLine();
			useraddress = scan.nextLine();
			usermobile = scan.nextLine();
			userpassword = scan.nextLine();
			logger.info("Choose your role\n 1. student\n2. Faculty");
			user_role_id = scan.nextInt();
			user = new User(userid, user_role_id, username, useremail, useraddress, usermobile, userpassword);
			result = usercontroller.insertUser(user);

			if (result > 0) {
				logger.info("Signup Successfull");

				logger.info("Enter your email :");
				scan.nextLine();
				email = scan.nextLine();
				logger.info("Enter your password :");
				password = scan.nextLine();
				user = usercontroller.loginUser(email, password);
				if (user == null)
					logger.info("Bad credentials");
				else if (user.getUserRoleId() == 1) {
					logger.info("Student Login successfull");
					new StudentView(user);
				} else if (user.getUserRoleId() == 2) {
					logger.info("Faculty Login successfull");
					new FacultyView(user);
				} else if (user.getUserRoleId() == 0) {
					logger.info("Admin Login successfull");
					new AdminView(user);
				}

			} else
				logger.info("Error in Signup");
			break;

		}

	}

}
