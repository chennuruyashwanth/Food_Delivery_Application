package com.tap.Utility.RestaurantOperations;

import java.util.Scanner;

import com.tap.DAOImpl.RestaurantDAOImpl;
import com.tap.Model.Restaurant;

public class GetRestaurant {
	
	public static void main(String[] args)
	{
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter the restaurantId: ");
		int restaurantId = scan.nextInt();
		
		RestaurantDAOImpl restaurantDAOImpl = new RestaurantDAOImpl();
		
		Restaurant restaurant = restaurantDAOImpl.getRestaurant(restaurantId);
		
		if(restaurant == null)
		{
			System.out.println("No Restaurant found");
		}
		else
		{
			System.out.println(restaurant);
		}
		
	}

}
