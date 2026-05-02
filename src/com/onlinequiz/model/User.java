package com.onlinequiz.model;

public class User {
 private int userId;
 private int userRoleId;
 private String userName;
 private String userEmail;
 private String UserAddress;
 private String UserMobile;
 private String UserPassword;
public int getUserRoleId() {
	return userRoleId;
}
public void setUserRoleId(int userRoleId) {
	this.userRoleId = userRoleId;
}
public String getUserMobile() {
	return UserMobile;
}
public void setUserMobile(String userMobile) {
	UserMobile = userMobile;
}
public String getUserPassword() {
	return UserPassword;
}
public void setUserPassword(String userPassword) {
	UserPassword = userPassword;
}
public int getUserId() {
	return userId;
}
public void setUserId(int userId) {
	this.userId = userId;
}
public String getUserName() {
	return userName;
}
public void setUserName(String userName) {
	this.userName = userName;
}
public String getUserEmail() {
	return userEmail;
}
public void setUserEmail(String userEmail) {
	this.userEmail = userEmail;
}
public String getUserAddress() {
	return UserAddress;
}
public void setUserAddress(String userAddress) {
	UserAddress = userAddress;
}
public User(int userId, int userRoleId, String userName, String userEmail, String userAddress, String userMobile,
		String userPassword) {
	super();
	this.userId = userId;
	this.userRoleId = userRoleId;
	this.userName = userName;
	this.userEmail = userEmail;
	UserAddress = userAddress;
	UserMobile = userMobile;
	UserPassword = userPassword;
}

 
}
