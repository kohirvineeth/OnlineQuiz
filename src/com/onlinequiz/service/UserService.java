package com.onlinequiz.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.onlinequiz.model.User;

public class UserService implements UserCrudOperations {

	@Override
	public int insertUser(User user) {

		int results = 0;
		try {

			/*
			 * The getConnection() method of Java DriverManager class attempts to establish
			 * a connection to the database.Here we are creating a connection object.
			 */
			Connection con = UserDbConnection.getConnection();

			// we are inserting values into the User Table
			String query = "insert into user(username,usermobile,useremail,useraddress,userpassword,user_role_id) values(?,?,?,?,?,?)";

			/*
			 * PreparedStatement is created, the SQL query is passed as a parameter.When the
			 * PreparedStatement is executed, Database can just run the query instead of
			 * first compiling it.
			 */
			PreparedStatement ps = con.prepareStatement(query);

			// This method can be used to set string value at the given parameter index.
			ps.setString(1, user.getUserName());
			ps.setString(2, user.getUserMobile());
			ps.setString(3, user.getUserEmail());
			ps.setString(4, user.getUserAddress());
			ps.setString(5, user.getUserPassword());

			// This method can be used to set integer value at the given parameter index.
			ps.setInt(6, user.getUserRoleId());

			/*
			 * The method can be used to create, drop, insert, update, delete etc. It
			 * returns int type.
			 */
			results = ps.executeUpdate();

			// Closing the JDBC Connection
			con.close();
		} catch (Exception e) {
			e.printStackTrace();

		}
		return results;
	}

	@Override
	public int updateUser(User user) {

		int results = 0;
		try {

			/*
			 * The getConnection() method of Java DriverManager class attempts to establish
			 * a connection to the database.Here we are creating a connection object.
			 */
			Connection con = UserDbConnection.getConnection();

			// we are updating values of the User Table
			String query = "update user set useraddress=?,username=?,useremail=?,userpassword=?,usermobile=? where userid=?";

			/*
			 * PreparedStatement is created, the SQL query is passed as a parameter.When the
			 * PreparedStatement is executed, Database can just run the query instead of
			 * first compiling it.
			 */
			PreparedStatement ps = con.prepareStatement(query);

			// This method can be used to set integer value at the given parameter index.
			ps.setInt(6, user.getUserId());

			// This method can be used to set string value at the given parameter index.
			ps.setString(2, user.getUserName());
			ps.setString(3, user.getUserEmail());
			ps.setString(1, user.getUserAddress());
			ps.setString(4, user.getUserPassword());
			ps.setString(5, user.getUserMobile());

			// The method can be used to create, drop, insert, update, delete etc. It
			// returns int type.
			results = ps.executeUpdate();

			// Closing the JDBC Connection
			con.close();
		} catch (Exception e) {
			e.printStackTrace();

		}
		return results;
	}

	@Override
	public int deleteUser(int id) {

		int result = 0;
		try {

			/*
			 * The getConnection() method of Java DriverManager class attempts to establish
			 * a connection to the database.Here we are creating a connection object.
			 */
			Connection con = UserDbConnection.getConnection();

			/*
			 * PreparedStatement is created, the SQL query is passed as a parameter.When the
			 * PreparedStatement is executed, Database can just run the query instead of
			 * first compiling it.Here we pass delete query statement.
			 */
			PreparedStatement ps = con.prepareStatement("delete from user where userid=?");

			// This method can be used to set integer value at the given parameter index.
			ps.setInt(1, id);

			/*
			 * The method can be used to create, drop, insert, update, delete etc. It
			 * returns int type.
			 */
			result = ps.executeUpdate();

			// Closing the JDBC connection
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public List<User> getAllusers() {
		ArrayList<User> list = new ArrayList<>();
		try {

			/*
			 * The getConnection() method of Java DriverManager class attempts to establish
			 * a connection to the database.Here we are creating a connection object.
			 */
			Connection con = UserDbConnection.getConnection();

			Statement stmt = con.createStatement();

			/*
			 * a list of items or tables is generated on executing the query of User table
			 * and it is stored in a ResultSet
			 */
			ResultSet rs = stmt.executeQuery("select * from user");

			while (rs.next()) {

				list.add(new User(rs.getInt(1), rs.getInt(2), rs.getString(3), rs.getString(4), rs.getString(5),
						rs.getString(6), rs.getString(7)));

			}
			stmt.close();

			// Closing the JDBC Connection
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public User getUserById(int id) {
		User user = null;
		try {

			/*
			 * The getConnection() method of Java DriverManager class attempts to establish
			 * a connection to the database.Here we are creating a connection object.
			 */
			Connection con = UserDbConnection.getConnection();

			/*
			 * PreparedStatement is created, the SQL query is passed as a parameter.When the
			 * PreparedStatement is executed, Database can just run the query instead of
			 * first compiling it.Here we pass select query statement.
			 */
			PreparedStatement ps = con.prepareStatement("Select * from user where userid=?");

			// This method can be used to set integer value at the given parameter index.
			ps.setInt(1, id);

			/*
			 * a list of items or tables is generated on executing the query and it is
			 * stored in a ResultSet
			 */
			ResultSet rs = ps.executeQuery();
			if (rs.next())
				user = new User(rs.getInt(1), rs.getInt(2), rs.getString(3), rs.getString(4), rs.getString(5),
						rs.getString(6), rs.getString(7));

			// Closing the Connection
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return user;

	}

	@Override
	public User loginUser(String email, String password) {
		// TODO Auto-generated method stub
		User user = null;
		try {

			/*
			 * The getConnection() method of Java DriverManager class attempts to establish
			 * a connection to the database.Here we are creating a connection object.
			 */
			Connection con = UserDbConnection.getConnection();

			/*
			 * PreparedStatement is created, the SQL query is passed as a parameter.When the
			 * PreparedStatement is executed, Database can just run the query instead of
			 * first compiling it.Here we pass select query statement of user table.
			 */
			PreparedStatement ps = con.prepareStatement("Select * from user where useremail=? and userpassword=? ");

			// This method can be used to set string value at the given parameter index.
			ps.setString(1, email);
			ps.setString(2, password);

			/*
			 * a list of items or tables is generated on executing the query and it is
			 * stored in a ResultSet
			 */
			ResultSet rs = ps.executeQuery();
			if (rs.next())
				user = new User(rs.getInt(1), rs.getInt(2), rs.getString(3), rs.getString(4), rs.getString(5),
						rs.getString(6), rs.getString(7));

			// Closing the JDBC Connection
			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return user;
	}

}
