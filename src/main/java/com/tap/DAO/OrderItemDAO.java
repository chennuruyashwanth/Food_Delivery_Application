package com.tap.DAO;

import java.util.List;

import com.tap.Model.OrderItem;

public interface OrderItemDAO {

	void addOrder(OrderItem orderItem);
	
	OrderItem getOrderItem(int orderItemID);
	
	List<OrderItem>getAllOrderItems();
	
	void updateOrderItem(OrderItem orderItem);
	
	void deleteOrderItem(int orderItemId);
	
}
