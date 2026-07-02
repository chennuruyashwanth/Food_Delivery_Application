package com.tap.Utility.UserOperations;

import java.sql.Timestamp;
import java.util.Scanner;

import com.tap.DAOImpl.UserDAOImpl;
import com.tap.Model.User;

public class AddUser {
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.print("Enter the userName: ");
		String userName = scan.nextLine();
		System.out.print("Enter the password: ");
		String password = scan.nextLine();
		System.out.print("Enter the email: ");
		String email = scan.nextLine();
		System.out.print("Enter the address: ");
		String address = scan.nextLine();
		System.out.println("Enter the role: ");
		String role = scan.nextLine();
		
		Timestamp createdDate = new Timestamp(System.currentTimeMillis());
		Timestamp lastLoginDate = new Timestamp(System.currentTimeMillis());
		
		User user = new User(userName, password, email, address, role);
		
		UserDAOImpl userDao = new UserDAOImpl();
		
		int i = userDao.addUser(user);
		
		System.out.print(i +" user added");
	}

}
