package com.tap.Utility.RestaurantOperations;

import java.util.Scanner;

import com.tap.DAOImpl.RestaurantDAOImpl;
import com.tap.Model.Restaurant;

public class UpdateRestaurant {
	
	public static void main(String[] args)
	{
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter the restaurantId: ");
		int restaurantId = scan.nextInt();
		
		RestaurantDAOImpl restaurantDAOImpl = new RestaurantDAOImpl();
		
		Restaurant restaurant = restaurantDAOImpl.getRestaurant(restaurantId);
		
		System.out.println("Enter the field you want to update: (Name, CuisineType, DeliveryTime, Address, Rating, IsActive");
		
		String field = scan.next();
		
		if(field.equalsIgnoreCase("Name"))
		{
			System.out.println("Enter the new Name: ");
			String newName = scan.next();
			
			restaurant.setName(newName);
			
			restaurantDAOImpl.updateRestaurant(restaurant);
		}
		else if(field.equalsIgnoreCase("CuisineType"))
		{
			System.out.println("Enter the new CuisineType: ");
			String newCuisineType = scan.next();
			
			restaurant.setCuisineType(newCuisineType);
			
			restaurantDAOImpl.updateRestaurant(restaurant);
		}
		else if(field.equalsIgnoreCase("DeliveryTime"))
		{
			System.out.println("Enter the new DeliveryTime: ");
			int newDeliveryTime = scan.nextInt();
			
			restaurant.setDeliveryTime(newDeliveryTime);
			
			restaurantDAOImpl.updateRestaurant(restaurant);
		}
		else if(field.equalsIgnoreCase("Address"))
		{
			System.out.println("Enter the new Address: ");
			String newAddress = scan.next();
			
			restaurant.setAddress(newAddress);
			
			restaurantDAOImpl.updateRestaurant(restaurant);
		}
		else if(field.equalsIgnoreCase("Rating"))
		{
			System.out.println("Enter the new Rating: ");
			double newRating = scan.nextDouble();
			
			restaurant.setRating(newRating);
			
			restaurantDAOImpl.updateRestaurant(restaurant);
		}
		else
		{
			System.out.println("Enter the valid field...");
		}
		
		
		
	}

}
