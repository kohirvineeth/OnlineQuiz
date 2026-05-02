package com.onlinequiz.service;

import java.sql.Connection;
import java.sql.DriverManager;

public class UserDbConnection {
	public static Connection getConnection() {
		Connection con = null;
		try {

			/*
			 * We pass instructions to the ClassLoader to load class in memory at runtime.It
			 * loads and after the connection gets established
			 */
			Class.forName("com.mysql.cj.jdbc.Driver");

			/*
			 * The getConnection() method of Java DriverManager class attempts to establish
			 * a connection to the database in which we pass database url,username and
			 * password
			 */
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/onlinequiz", "root",
					"root");
			System.out.println("Connection Successful : " + con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return con;
	}
}
