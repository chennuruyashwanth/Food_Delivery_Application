package com.tap.Utility.MenuOperations;

import java.util.Scanner;

import com.tap.DAOImpl.MenuDAOImpl;
import com.tap.Model.Menu;

public class GetMenuById {

    public static void main(String[] args) {

        MenuDAOImpl dao = new MenuDAOImpl();
        
        Scanner scan = new Scanner(System.in);
        
        System.out.print("Enter the MenuID: ");
        int id = scan.nextInt();
        scan.nextLine();
        Menu menu = dao.getMenuById(id);

        if(menu != null) {

            System.out.println("Menu ID : " + menu.getMenuId());
            System.out.println("Item Name : " + menu.getItemName());
            System.out.println("Price : " + menu.getPrice());
            System.out.println("Category : " + menu.getCategory());

        } else {
            System.out.println("Menu Not Found");
        }
    }
}