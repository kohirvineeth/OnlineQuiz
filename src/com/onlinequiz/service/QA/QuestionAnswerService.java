package com.onlinequiz.service.QA;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.onlinequiz.model.QuestionAnswer;
import com.onlinequiz.service.UserDbConnection;

public class QuestionAnswerService implements QuestionAnswerCrudOperations {

	@Override
	public int addQuestion(QuestionAnswer qa) {
		int results = 0;
		try {

			/*
			 * The getConnection() method of Java DriverManager class attempts to establish
			 * a connection to the database
			 */
			Connection con = UserDbConnection.getConnection();

			// we are inserting values into the qa(QuestionAnswer)Table
			String query = "insert into qa(quiz_id,question,option1,option2,option3,option4,answer) values(?,?,?,?,?,?,?)";

			/*
			 * PreparedStatement is created, the SQL query is passed as a parameter.When the
			 * PreparedStatement is executed, Database can just run the query instead of
			 * first compiling it.
			 */
			PreparedStatement ps = con.prepareStatement(query);

			// This method can be used to set integer value at the given parameter index.
			ps.setInt(1, qa.getQuizId());

			// This method can be used to set string value at the given parameter index.
			ps.setString(2, qa.getQuizQuestion());
			ps.setString(3, qa.getOption1());
			ps.setString(4, qa.getOption2());
			ps.setString(5, qa.getOption3());
			ps.setString(6, qa.getOption4());
			ps.setString(7, qa.getAnswer());

			/*
			 * The method can be used to create, drop, insert, update, delete etc. It
			 * returns int type.
			 */
			results = ps.executeUpdate();

			// Closing the Connection
			con.close();
		} catch (Exception e) {
			e.printStackTrace();

		}
		return results;
	}

	@Override
	public int updateQusetion(QuestionAnswer qa) {
		int results = 0;
		try {

			/*
			 * The getConnection() method of Java DriverManager class attempts to establish
			 * a connection to the database
			 */
			Connection con = UserDbConnection.getConnection();

			// we are updating values of the qa(QuestionAnswer)Table
			String query = "update qa set question=?,option1=?,option2=?,option3=?,option4=?,answer=? where question_id=?";

			/*
			 * PreparedStatement is created, the SQL query is passed as a parameter.When the
			 * PreparedStatement is executed, Database can just run the query instead of
			 * first compiling it.
			 */
			PreparedStatement ps = con.prepareStatement(query);

			// This method can be used to set integer value at the given parameter index.
			ps.setInt(7, qa.getQuestionId());

			// This method can be used to set string value at the given parameter index.
			ps.setString(1, qa.getQuizQuestion());
			ps.setString(2, qa.getOption1());
			ps.setString(3, qa.getOption2());
			ps.setString(4, qa.getOption3());
			ps.setString(5, qa.getOption4());
			ps.setString(6, qa.getAnswer());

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
	public int deletQuestion(int id) {
		int result = 0;
		try {

			/*
			 * The getConnection() method of Java DriverManager class attempts to establish
			 * a connection to the database
			 */
			Connection con = UserDbConnection.getConnection();

			/*
			 * PreparedStatement is created, the SQL delete statement is passed as a
			 * parameter.When the PreparedStatement is executed, Database can just run the
			 * query instead of first compiling it
			 */
			PreparedStatement ps1 = con.prepareStatement("delete from qa where question_id=?");

			// This method can be used to set integer value at the given parameter index.
			ps1.setInt(1, id);

			/*
			 * The method can be used to create, drop, insert, update, delete etc. It
			 * returns int type.
			 */
			result = ps1.executeUpdate();

			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public List<QuestionAnswer> getAllQuestions(int id) {
		ArrayList<QuestionAnswer> list = new ArrayList<>();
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
			PreparedStatement ps = con.prepareStatement("Select * from qa where quiz_id=?");

			// This method can be used to set integer value at the given parameter index.
			ps.setInt(1, id);

			/*
			 * a list of items or tables is generated on executing the query and it is
			 * stored in a ResultSet
			 */
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				list.add(new QuestionAnswer(rs.getInt(1), rs.getInt(2), rs.getString(3), rs.getString(4),
						rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8)));

			}

			// Closing the Connection
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public QuestionAnswer getQuestionById(int id) {

		return null;
	}

}
