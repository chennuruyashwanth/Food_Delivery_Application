package com.tap.Utility.OrderOperations;

import java.util.Scanner;

import com.tap.DAOImpl.OrderDAOImpl;
import com.tap.Model.Order;

public class UpdateOrder {

	public static void main(String[] args) {

		
		Scanner scan = new Scanner(System.in);
		
		System.out.print("Enter the OrderId: ");
		int orderId = scan.nextInt();
		
		OrderDAOImpl orderDAOImpl = new OrderDAOImpl();
		
		Order order = orderDAOImpl.getOrder(orderId);
		
		System.out.print("Enter the field you want to update: (userId, restaurantId, totalAmount, status, paymentMethod): ");
		
		String field = scan.next();
		
		if(field.equalsIgnoreCase("userId"))
		{
			System.out.println("Enter the new userId: ");
			int newUserId = scan.nextInt();
			
			order.setUserId(newUserId);
			
			orderDAOImpl.updateOrder(order);
			
		}
		else if(field.equalsIgnoreCase("restaurantId"))
		{
			System.out.println("Enter the new restaurantId: ");
			int newRestaurantId = scan.nextInt();
			
			order.setRestaurantId(newRestaurantId);
			
			orderDAOImpl.updateOrder(order);
			
		}
		else if(field.equalsIgnoreCase("totalAmount"))
		{
			System.out.println("Enter the new totalAmount: ");
			double newTotalAmount= scan.nextDouble();
			
			order.setTotalAmount(newTotalAmount);
			
			orderDAOImpl.updateOrder(order);
			
		}
		else if(field.equalsIgnoreCase("status"))
		{
			System.out.println("Enter the new status: ");
			String newStatus = scan.next();
			
			order.setStatus(newStatus);
			
			orderDAOImpl.updateOrder(order);
			
		}
		else if(field.equalsIgnoreCase("paymentMethod"))
		{
			System.out.println("Enter the new paymentMethod: ");
			String newPaymentMethod = scan.next();
			
			order.setPaymentMethod(newPaymentMethod);
			
			orderDAOImpl.updateOrder(order);
			
		}
		else
		{
			System.out.println("Enter the valid field...");
		}
		
	}

}
