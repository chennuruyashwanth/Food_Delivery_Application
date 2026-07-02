package com.tap.Utility.UserOperations;

import java.util.Scanner;

import com.tap.DAOImpl.UserDAOImpl;

public class DeleteUser {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		int userId = scan.nextInt();
		
		UserDAOImpl user = new UserDAOImpl();
		
		user.deleteUser(userId);
		
	}

}
