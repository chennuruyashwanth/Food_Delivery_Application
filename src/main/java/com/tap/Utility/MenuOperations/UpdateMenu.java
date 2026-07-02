package com.tap.Utility.MenuOperations;

import com.tap.DAOImpl.MenuDAOImpl;
import com.tap.Model.Menu;

public class UpdateMenu {

    public static void main(String[] args) {

        MenuDAOImpl dao = new MenuDAOImpl();

        Menu menu = dao.getMenuById(1);

        if(menu != null) {

            menu.setItemName("Special Chicken Biryani");
            menu.setPrice(299.00);

            dao.updateMenu(menu);
            System.out.println("Menu Updated Successfully");
        }
    }
}