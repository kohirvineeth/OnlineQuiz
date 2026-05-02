package com.onlinequiz.controller;

import java.util.List;

import com.onlinequiz.model.User;
import com.onlinequiz.service.UserService;

public class UserController {
      UserService userService;
      public UserController()
      {
    	  userService=new UserService();
      }
	public int insertUser(User user) {
		
		return userService.insertUser(user);
	}

	
	public int updateUser(User user) {
		// TODO Auto-generated method stub
		
		return userService.updateUser(user);
	}

	
	public int deleteUser(int id) {
		// TODO Auto-generated method stub
		
		return userService.deleteUser(id);
		
	}

	
	public List<User> getAllusers() {
		// TODO Auto-generated method stub
		return userService.getAllusers();
	}

	
	public User getUserById(int id) {
		// TODO Auto-generated method stub
		return userService.getUserById(id);
	}
	
	public User loginUser(String email, String password) {
		return userService.loginUser(email, password);
	}
	
	
}
