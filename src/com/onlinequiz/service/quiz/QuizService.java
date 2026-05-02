package com.onlinequiz.service.quiz;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.onlinequiz.model.Quiz;
import com.onlinequiz.service.UserDbConnection;

public class QuizService implements QuizCrudOperations {

	@Override
	public int createtQuiz(Quiz quiz) {
		int results = 0;
		try {

			/*
			 * The getConnection() method of Java DriverManager class attempts to establish
			 * a connection to the database
			 */
			Connection con = UserDbConnection.getConnection();

			// we are inserting values into the quiz Table
			String query = "insert into quiz(user_created_id,quizname) values(?,?)";

			/*
			 * PreparedStatement is created, the SQL query is passed as a parameter.When the
			 * PreparedStatement is executed, Database can just run the query instead of
			 * first compiling it.
			 */
			PreparedStatement ps = con.prepareStatement(query);

			// This method can be used to set integer value at the given parameter index.
			ps.setInt(1, quiz.getUserCreatedId());

			// This method can be used to set string value at the given parameter index.
			ps.setString(2, quiz.getQuizName());

			/*
			 * The method can be used to create, drop, insert, update, delete etc. It
			 * returns int type.
			 */
			results = ps.executeUpdate();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();

		}
		return results;
	}

	@Override
	public int updateQuiz(Quiz quiz) {
		int results = 0;
		try {

			/*
			 * The getConnection() method of Java DriverManager class attempts to establish
			 * a connection to the database
			 */
			Connection con = UserDbConnection.getConnection();

			// we are updating values of the quiz Table
			String query = "update quiz set quizname=? where quiz_id=?";

			/*
			 * PreparedStatement is created, the SQL query is passed as a parameter.When the
			 * PreparedStatement is executed, Database can just run the query instead of
			 * first compiling it.
			 */
			PreparedStatement ps = con.prepareStatement(query);

			// This method can be used to set string value at the given parameter index.
			ps.setString(1, quiz.getQuizName());

			// This method can be used to set integer value at the given parameter index.
			ps.setInt(2, quiz.getQuizId());

			/*
			 * The method can be used to create, drop, insert, update, delete etc. It
			 * returns int type.
			 */
			results = ps.executeUpdate();
			con.close();
		} catch (Exception e) {
			e.printStackTrace();

		}
		return results;
	}

	@Override
	public int deleteQuiz(int id) {

		int result = 0;
		try {

			/*
			 * The getConnection() method of Java DriverManager class attempts to establish
			 * a connection to the database
			 */
			Connection con = UserDbConnection.getConnection();

			/*
			 * PreparedStatement is created, the SQL delete query is passed as a
			 * parameter.When the PreparedStatement is executed, Database can just run the
			 * query instead of first compiling it.
			 */
			PreparedStatement ps = con.prepareStatement("delete from quiz where quiz_id=?");
			PreparedStatement ps1 = con.prepareStatement("delete from qa where quiz_id=?");

			// This method can be used to set integer value at the given parameter index.
			ps.setInt(1, id);
			ps1.setInt(1, id);

			/*
			 * The method can be used to create, drop, insert, update, delete etc. It
			 * returns int type.
			 */
			result = ps.executeUpdate();
			ps1.executeUpdate();

			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public Quiz getQuizById(int id) {
		Quiz quiz = null;
		try {

			/*
			 * The getConnection() method of Java DriverManager class attempts to establish
			 * a connection to the database
			 */
			Connection con = UserDbConnection.getConnection();
			/*
			 * PreparedStatement is created, the SQL select query is passed as a
			 * parameter.When the PreparedStatement is executed, Database can just run the
			 * query instead of first compiling it.
			 */
			PreparedStatement ps = con.prepareStatement("Select * from quiz where quiz_id=?");

			// This method can be used to set integer value at the given parameter index.
			ps.setInt(1, id);

			/*
			 * a list of items or tables is generated on executing the query and it is
			 * stored in a ResultSet
			 */
			ResultSet rs = ps.executeQuery();
			if (rs.next())
				quiz = new Quiz(rs.getInt(1), rs.getInt(2), rs.getString(3));

			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return quiz;
	}

	@Override
	public List<Quiz> getAllQuizes(int id) {
		ArrayList<Quiz> list = new ArrayList<>();
		try {

			/*
			 * The getConnection() method of Java DriverManager class attempts to establish
			 * a connection to the database
			 */
			Connection con = UserDbConnection.getConnection();

			/*
			 * PreparedStatement is created, the SQL query is passed as a parameter.When the
			 * PreparedStatement is executed, Database can just run the query instead of
			 * first compiling it.
			 */
			PreparedStatement ps = con.prepareStatement("Select * from quiz where user_created_id=?");

			// This method can be used to set integer value at the given parameter index.
			ps.setInt(1, id);

			/*
			 * a list of items or tables is generated on executing the query and it is
			 * stored in a ResultSet
			 */
			ResultSet rs = ps.executeQuery();
			// Add all Records in ArrayList

			while (rs.next()) {

				list.add(new Quiz(rs.getInt(1), rs.getInt(2), rs.getString(3)));

			}

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public int getRecentQuiz(int id) {
		// TODO Auto-generated method stub
		int result = 0;
		try {

			/*
			 * The getConnection() method of Java DriverManager class attempts to establish
			 * a connection to the database
			 */
			Connection con = UserDbConnection.getConnection();

			Statement stmt = con.createStatement();

			/*
			 * a list of items or tables is generated on executing the query of quiz and it
			 * is stored in a ResultSet
			 */
			ResultSet rs = stmt.executeQuery("Select max(quiz_id) from quiz where user_created_id");

			if (rs.next())
				result = rs.getInt(1);
			else
				result = 0;

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

}
