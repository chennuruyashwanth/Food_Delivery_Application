package com.tap.Utility.OrderOperations;

import java.util.Scanner;

import com.tap.DAOImpl.OrderDAOImpl;
import com.tap.Model.Order;

public class GetOrder {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter the OrderId: ");
		int orderId = scan.nextInt();
		
		OrderDAOImpl orderDAOImpl = new OrderDAOImpl();
		
		Order order = orderDAOImpl.getOrder(orderId);
		
		if(order == null)
		{
			System.out.println("No Order found");
		}
		else
		{
			System.out.println(order);
		}
		
	}

}
