package com.tap.Utility.UserOperations;

import java.util.Scanner;

import com.tap.DAOImpl.UserDAOImpl;
import com.tap.Model.User;

public class UpdateUser {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		
		System.out.print("Enter the userId: ");
		int userId = scan.nextInt();
		
		UserDAOImpl userDao = new UserDAOImpl();
		
		User user = userDao.getUser(userId);
		
		System.out.print("Enter a field to update: (Name, Password, Email, Address): ");
		
		String field = scan.next();
		
		if(field.equalsIgnoreCase("Name"))
		{
			System.out.print("Enter the New Name: ");
			String newName = scan.next();
			
			user.setUserName(newName);
			
			userDao.updateUser(user);
		}
		else if(field.equalsIgnoreCase("Password"))
		{
			System.out.print("Enter the New Password: ");
			String newPassword = scan.next();
			
			user.setPassword(newPassword);
			
			userDao.updateUser(user);
		}
		else if(field.equalsIgnoreCase("Email"))
		{
			System.out.print("Enter the New Email: ");
			String newEmail = scan.next();
			
			user.setEmail(newEmail);
			
			userDao.updateUser(user);
		}
		else if(field.equalsIgnoreCase("Address"))
		{
			System.out.print("Enter the New Name: ");
			String newAddress = scan.next();
			
			user.setAddress(newAddress);
			
			userDao.updateUser(user);
		}
		else
		{
			System.out.println("Enter the Valid Field...");
		}
		
	}

}
