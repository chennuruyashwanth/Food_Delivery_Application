package com.tap.Utility.RestaurantOperations;

import java.util.Scanner;

import com.tap.DAOImpl.RestaurantDAOImpl;

public class DeleteRestaurant {
	
	public static void main(String[] args)
	{
		Scanner scan = new Scanner(System.in);
		
		int restaurantId = scan.nextInt();
		
		RestaurantDAOImpl restaurantDAOImpl = new RestaurantDAOImpl();
		
		restaurantDAOImpl.deleteRestaurant(restaurantId);
	}

}
