package com.tap.Utility.OrderOperations;

import java.util.Scanner;

import com.tap.DAOImpl.OrderDAOImpl;

public class DeleteOrder {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		
		System.out.print("Enter the orderId you need to delete: ");
		int orderId = scan.nextInt();
		
		OrderDAOImpl orderDAOImpl = new OrderDAOImpl();
		
		orderDAOImpl.deleteOrder(orderId);
		
	}

}
