package com.tap.Utility.UserOperations;

import java.util.Scanner;

import com.tap.DAOImpl.UserDAOImpl;
import com.tap.Model.User;

public class GetUser {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter the userId: ");
		int userId = scan.nextInt();
		
		UserDAOImpl user = new UserDAOImpl();
		
		User u = user.getUser(userId);
		
		if(u == null)
		{
			System.out.print("No User Found");
		}
		else
		{
			System.out.println(u);
		}
		
	}

}
