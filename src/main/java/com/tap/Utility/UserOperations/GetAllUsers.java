package com.tap.Utility.UserOperations;

import java.util.List;

import com.tap.DAOImpl.UserDAOImpl;
import com.tap.Model.User;

public class GetAllUsers {

	public static void main(String[] args) {

		UserDAOImpl user = new UserDAOImpl();
		
		List<User>allUser = user.getAllUsers();
		
		for(User users : allUser)
		{
			System.out.println(users);
		}
		
	}

}
