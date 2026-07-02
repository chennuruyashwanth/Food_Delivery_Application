package com.tap.Utility.OrderItemOperations;

import java.util.List;

import com.tap.DAOImpl.OrderItemDAOImpl;
import com.tap.Model.OrderItem;

public class GetAllOrderItems {

    public static void main(String[] args) {

        OrderItemDAOImpl dao = new OrderItemDAOImpl();

        List<OrderItem> orderItems = dao.getAllOrderItems();

        for(OrderItem item : orderItems) {
            System.out.println(item);
        }
    }
}
