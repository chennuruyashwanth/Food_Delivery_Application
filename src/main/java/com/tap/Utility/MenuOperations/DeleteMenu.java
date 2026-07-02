package com.tap.Utility.MenuOperations;

import java.util.Scanner;

import com.tap.DAOImpl.MenuDAOImpl;

public class DeleteMenu {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter Menu ID: ");
        int menuId = scan.nextInt();

        MenuDAOImpl dao = new MenuDAOImpl();

        dao.deleteMenu(menuId);

        System.out.println("Menu Deleted Successfully");

    }
}
