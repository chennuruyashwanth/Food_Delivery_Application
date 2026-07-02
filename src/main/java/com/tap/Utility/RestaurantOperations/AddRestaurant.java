package com.tap.Utility.RestaurantOperations;

import java.util.Scanner;

import com.tap.DAOImpl.RestaurantDAOImpl;
import com.tap.Model.Restaurant;

public class AddRestaurant {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		System.out.print("Enter the name: ");
		String name = scan.nextLine();
		System.out.print("Enter the cuisineType: ");
		String cuisineType = scan.nextLine();
		System.out.print("Enter the deliveryTime: ");
		int deliveryTime = scan.nextInt();
		scan.nextLine();
		System.out.print("Enter the address: ");
		String address = scan.nextLine();
		System.out.print("Enter the rating: ");
		double rating = scan.nextDouble();
		System.out.print("Enter yes or no: ");

		String input = scan.next();

		boolean isActive = false;
		
		if (input.equalsIgnoreCase("Yes")) {
			isActive = true;
		} else {
			isActive = false;
		}

		Restaurant restaurant = new Restaurant(name, cuisineType, deliveryTime, address, rating, isActive);

		RestaurantDAOImpl restaurantDaoImpl = new RestaurantDAOImpl();

		restaurantDaoImpl.addRestaurant(restaurant);
		System.out.print(restaurant);
	}
}
