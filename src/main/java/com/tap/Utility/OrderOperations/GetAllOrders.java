package com.tap.Utility.OrderOperations;

import java.util.List;

import com.tap.DAOImpl.OrderDAOImpl;
import com.tap.Model.Order;

public class GetAllOrders {
	
	public static void main(String[] args)
	{
		OrderDAOImpl orderDAOImpl = new OrderDAOImpl();
		
		List<Order> allOrders = orderDAOImpl.getAllOrders();
		
		for(Order orders : allOrders)
		{
			System.out.println(orders);
		}
	}

}
