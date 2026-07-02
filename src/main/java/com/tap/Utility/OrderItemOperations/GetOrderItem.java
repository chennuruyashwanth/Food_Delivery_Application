package com.tap.Utility.OrderItemOperations;

import java.util.Scanner;

import com.tap.DAOImpl.OrderItemDAOImpl;

import com.tap.Model.OrderItem;

public class GetOrderItem {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter OrderItem ID: ");
        int orderItemId = scan.nextInt();

        OrderItemDAOImpl dao = new OrderItemDAOImpl();

        OrderItem orderItem = dao.getOrderItem(orderItemId);

        if(orderItem != null) {
            System.out.println(orderItem);
        } else {
            System.out.println("OrderItem Not Found");
        }

    }
}


