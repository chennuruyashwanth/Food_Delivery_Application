package com.tap.Utility.OrderItemOperations;

import java.util.Scanner;

import com.tap.DAOImpl.OrderItemDAOImpl;
import com.tap.Model.OrderItem;

public class AddOrderItem {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter Order ID: ");
        int orderId = scan.nextInt();

        System.out.print("Enter Menu ID: ");
        int menuId = scan.nextInt();

        System.out.print("Enter Quantity: ");
        int quantity = scan.nextInt();

        System.out.print("Enter Total Amount: ");
        double itemTotal = scan.nextDouble();

        OrderItem orderItem = new OrderItem();
        orderItem.setOrderId(orderId);
        orderItem.setMenuId(menuId);
        orderItem.setQuantity(quantity);
        orderItem.setItemTotal(itemTotal);

        OrderItemDAOImpl dao = new OrderItemDAOImpl();

        dao.addOrder(orderItem);
        
    }
}


