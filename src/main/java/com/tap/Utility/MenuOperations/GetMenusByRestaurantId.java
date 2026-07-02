package com.tap.Utility.MenuOperations;

import java.util.List;
import java.util.Scanner;

import com.tap.DAOImpl.MenuDAOImpl;
import com.tap.Model.Menu;

public class GetMenusByRestaurantId {

    public static void main(String[] args) {

        MenuDAOImpl dao = new MenuDAOImpl();
        
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the RestaurantID: ");
        int i = scan.nextInt();
        scan.nextLine();
        List<Menu> menus = dao.getMenusByRestaurantId(i);

        for(Menu menu : menus) {

            System.out.println(
                    menu.getMenuId() + " "
                    + menu.getItemName() + " "
                    + menu.getPrice());
        }
    }
}
