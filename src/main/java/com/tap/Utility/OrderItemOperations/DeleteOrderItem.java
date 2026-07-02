package com.tap.Utility.OrderItemOperations;

import java.util.Scanner;

import com.tap.DAOImpl.OrderItemDAOImpl;

public class DeleteOrderItem {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter OrderItem ID: ");
        int orderItemId = scan.nextInt();

        OrderItemDAOImpl dao = new OrderItemDAOImpl();

        dao.deleteOrderItem(orderItemId);

        System.out.println("OrderItem Deleted Successfully");

    }
}