package com.onlinequiz.model;

public class Quiz {
private int quizId;
private int userCreatedId;
private String quizName;
public int getQuizId() {
	return quizId;
}
public void setQuizId(int quizId) {
	this.quizId = quizId;
}
public int getUserCreatedId() {
	return userCreatedId;
}
public void setUserCreatedId(int userCreatedId) {
	this.userCreatedId = userCreatedId;
}
public String getQuizName() {
	return quizName;
}
public void setQuizName(String quizName) {
	this.quizName = quizName;
}
public Quiz(int quizId, int userCreatedId, String quizName) {
	super();
	this.quizId = quizId;
	this.userCreatedId = userCreatedId;
	this.quizName = quizName;
}


}
