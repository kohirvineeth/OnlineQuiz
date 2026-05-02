package com.onlinequiz.view;

import java.util.List;
import java.util.Scanner;

import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;

import com.onlinequiz.controller.UserController;
import com.onlinequiz.model.User;

/*In this class, users(Faculty or Student) are supposed to add their account details,update their account details,delete their details and view their account details from database table
*/
public class UserView {
	public static final Logger logger = LogManager.getLogger(UserLoginSignup.class);

	public static void main(String[] args) {

		UserController usercontroller = new UserController();
		int result;
		User user = null;
		int userid = 0;
		int user_role_id;
		String username;
		String useremail;
		String useraddress;
		String usermobile;
		String userpassword;
		int choice;
		while (true) {
			logger.info("1. Add Record");
			logger.info("2. Update Record");
			logger.info("3. Delete Record");
			logger.info("4. View Records");
			logger.info("5. View a Record");
			logger.info("0. Exit ");
			Scanner sc = new Scanner(System.in);
			logger.info("Enter your choice");
			choice = sc.nextInt();

			switch (choice) {
			case 1:

				/*
				 * User adding their account details in table
				 * 
				 */
				logger.info("Enter Username , UserEmail , userAddress ,userMobile ,Password");
				sc.nextLine();
				username = sc.nextLine();
				useremail = sc.nextLine();
				useraddress = sc.nextLine();
				usermobile = sc.nextLine();
				userpassword = sc.nextLine();
				logger.info("Choose your role\n 1. student\n2. Faculty");
				user_role_id = sc.nextInt();
				user = new User(userid, user_role_id, username, useremail, useraddress, usermobile, userpassword);
				result = usercontroller.insertUser(user);
				if (result > 0)
					logger.info("Record Inserted");
				else
					logger.info("Record not inserted");
				break;
			case 2:

				/*
				 * User updating their account details in table
				 * 
				 */
				logger.info("Enter userid,Enter Username , UserEmail , userAddress ,userMobile ,Password ");
				userid = sc.nextInt();
				sc.nextLine();
				username = sc.nextLine();
				useremail = sc.nextLine();
				useraddress = sc.nextLine();
				usermobile = sc.nextLine();
				userpassword = sc.nextLine();
				logger.info("Choose your role\n 1. student\n2. Faculty");
				user_role_id = sc.nextInt();
				user = new User(userid, user_role_id, username, useremail, useraddress, usermobile, userpassword);
				result = usercontroller.updateUser(user);
				if (result > 0)
					logger.info("Record updated");
				else
					logger.info("Record not found");
				break;

			case 3:

				/*
				 * User deleting their account details entry from table by their id
				 * 
				 */
				logger.info("Enter UserId");
				userid = sc.nextInt();
				result = usercontroller.deleteUser(userid);
				if (result > 0)
					logger.info("Record deleted");
				else
					logger.info("Record not found");
				break;
			case 4:

				/*
				 * User can view their all the created account details form table
				 * 
				 */
				List<User> list = usercontroller.getAllusers();
				for (User user1 : list) {
					logger.info(user1.getUserId() + "\t" + user1.getUserName() + "\t" + user1.getUserEmail() + "\t"
							+ user1.getUserAddress() + "\t" + user1.getUserMobile() + "\t" + user1.getUserRoleId()
							+ "\t" + user1.getUserPassword());
				}
				break;

			case 5:

				/*
				 * User can view recently created account details form table
				 * 
				 */
				logger.info("Enter UserId");
				userid = sc.nextInt();
				user = usercontroller.getUserById(userid);
				logger.info("UserId=" + user.getUserId());
				logger.info("UserName=" + user.getUserName());
				logger.info("UserEmail=" + user.getUserEmail());
				logger.info("UserAddress=" + user.getUserAddress() + "\n" + "UserMobile=" + user.getUserMobile() + "\n"
						+ "UserRoleId=" + user.getUserRoleId() + "\n" + "UserPassword=" + user.getUserPassword());
				break;
			case 0:
				System.exit(0);

			}
		}

	}
}
