package com.onlinequiz.view;

import java.util.List;
import java.util.Scanner;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;

import com.onlinequiz.controller.UserController;
import com.onlinequiz.model.User;

/*In this class,after being properly logged in,admin can update their details,delete their details,View their details and can also view all the previously entered details
 * * 
 */
public class AdminView {

	public static final Logger logger = LogManager.getLogger(UserLoginSignup.class);
	User user;

	// we create a AdminView Constructor
	AdminView(User user) {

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
			logger.info("4. View All details");
			logger.info("0. Logout ");
			Scanner sc = new Scanner(System.in);
			logger.info("Enter your choice");
			choice = sc.nextInt();

			switch (choice) {

			case 1:

				// Admin updating details with username,email,address,mobile,password
				logger.info("Enter Username , UserEmail , userAddress ,userMobile ,Password ");

				userid = user.getUserId();
				sc.nextLine();
				username = sc.nextLine();
				useremail = sc.nextLine();
				useraddress = sc.nextLine();
				usermobile = sc.nextLine();
				userpassword = sc.nextLine();

				user_role_id = 0;
				user = new User(userid, user_role_id, username, useremail, useraddress, usermobile, userpassword);

				result = usercontroller.updateUser(user);
				if (result > 0)
					logger.info("Record updated");
				else
					logger.info("Record not found");
				break;

			case 2:

				// Admin deleting their entry from user table by the userId
				userid = user.getUserId();
				result = usercontroller.deleteUser(userid);
				if (result > 0)
					logger.info("Record deleted");
				else
					logger.info("Record not found");
				break;

			case 3:
				logger.info("Enter UserId");

				/*
				 * Admin can view details of their recently created account
				 */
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
				 * Admin can view all the created account details in the past
				 * 
				 */
				List<User> list = usercontroller.getAllusers();
				for (User user1 : list) {
					logger.info(user1.getUserId() + "\t" + user1.getUserName() + "\t" + user1.getUserEmail() + "\t"
							+ user1.getUserAddress() + "\t" + user1.getUserMobile() + "\t" + user1.getUserRoleId()
							+ "\t" + user1.getUserPassword());
				}
				break;
			case 0:
				System.exit(0);

			}
		}
	}
}
