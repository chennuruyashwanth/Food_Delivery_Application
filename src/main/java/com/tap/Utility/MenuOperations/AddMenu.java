package com.tap.Utility.MenuOperations;

import java.util.Scanner;

import com.tap.DAOImpl.MenuDAOImpl;
import com.tap.Model.Menu;

public class AddMenu {

    public static void main(String[] args) {
    	
    	Scanner scan = new Scanner(System.in);
    	
        Menu menu = new Menu();

        menu.setRestaurantId(1);
        
        System.out.print("Enter Item: ");
        String itemName = scan.nextLine();
        menu.setItemName(itemName);
        
        System.out.print("Enter the Description: ");
        String description = scan.nextLine();
        menu.setDescription(description);
        
        System.out.print("Enter the Price: ");
        double price = scan.nextDouble();
        scan.nextLine();
        menu.setPrice(price);
        
        System.out.print("Enter Availability: ");
        String availability = scan.next();
        if(availability.equalsIgnoreCase("Yes")) {
        menu.setAvailable(true);
        }
        else {
        	menu.setAvailable(false);
        }
        scan.nextLine();
        
        System.out.print("Enter the Category: ");
        String category = scan.nextLine();
        menu.setCategory(category);

        MenuDAOImpl dao = new MenuDAOImpl();
        dao.addMenu(menu);

        System.out.println("Menu Added Successfully");
    }
}