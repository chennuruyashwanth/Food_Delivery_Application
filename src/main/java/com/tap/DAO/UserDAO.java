package com.tap.DAO;

import java.util.List;

import com.tap.Model.User;

public interface UserDAO {
	
	int addUser(User user);
	User getUser(int userId);
	void updateUser(User user);
	void deleteUser(int UserId);
	User getUserByUsername(String username);
	List<User>getAllUsers();
	

}
