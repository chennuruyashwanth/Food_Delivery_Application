package com.tap.Utility.RestaurantOperations;

import java.util.List;

import com.tap.DAOImpl.RestaurantDAOImpl;
import com.tap.Model.Restaurant;

public class GetAllRestaurants {
	
	public static void main(String[] args) {
		
		RestaurantDAOImpl restaurantDAOImpl = new RestaurantDAOImpl();
		
		List<Restaurant> allRestaurants = restaurantDAOImpl.getAllRestaurants();
		
		for(Restaurant restaurants : allRestaurants)
		{
			System.out.println(restaurants);
		}
		
	}

}
