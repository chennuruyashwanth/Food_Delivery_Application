package com.tap.Utility.OrderOperations;

import java.sql.Timestamp;
import java.util.Scanner;

import com.tap.DAOImpl.OrderDAOImpl;
import com.tap.Model.Order;

public class AddOrder {
	
	public static void main(String[] args)
	{
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter the orderId: ");
		int orderId = scan.nextInt();
		System.out.print("Enter the restaurantId: ");
		int restaurantId = scan.nextInt();
		System.out.print("Enter the totalAmount: ");
		double totalAmount = scan.nextDouble();
		System.out.print("Enter the status: ");
		String status = scan.next();
		System.out.print("Enter the paymentMethod: ");
		String paymentMethod = scan.next();
		
		Timestamp orderDate = new Timestamp(System.currentTimeMillis());
		
		Order order = new Order(orderId, restaurantId, orderDate, totalAmount, status, paymentMethod);
		
		OrderDAOImpl orderDAOImpl = new OrderDAOImpl();
		
		orderDAOImpl.addOrder(order);
		System.out.println(order);
		
	}

}
