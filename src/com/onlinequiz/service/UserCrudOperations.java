package com.onlinequiz.service;

import java.util.List;

import com.onlinequiz.model.User;

public interface UserCrudOperations {
   int insertUser(User user);
   int updateUser(User user);
   int deleteUser(int id);
   User loginUser(String email,String password);
   List<User> getAllusers();
   User getUserById(int id);
}
