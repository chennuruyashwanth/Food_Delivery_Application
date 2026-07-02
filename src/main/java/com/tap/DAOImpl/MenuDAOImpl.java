package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.MenuDAO;
import com.tap.Model.Menu;
import com.tap.Utility.DBConnection;

public class MenuDAOImpl implements MenuDAO{
	
	public static Connection con = DBConnection.getConnection();
	public static PreparedStatement pstmt;
	public static ResultSet res;
	public static Statement stmt;
	
	private static final String INSERT = "insert into menu(restaurantId, itemName, description, price, isAvailable, category, createdAt, updatedAt, deletedAt)"
			+ " values(?,?,?,?,?,?,?,?,?)";
	
	private static final String GET_BY_ID= "select * from menu where menuId = ?";
	
	private static final String GET_ALL  = "select * from menu";
	
	private static final String GET_BY_RESTAURANT_ID = "select * from menu where restaurantId = ?";
	
	private static final String UPDATE = "update menu set itemName=?, description=?, price=?, isAvailable=?, category=?, where menuId=?";
	
	private static final String DELETE = "delete from menu where menuId = ?";
	
	@Override
	public void addMenu(Menu menu) {

		try {
			pstmt = con.prepareStatement(INSERT);
			
			pstmt.setInt(1, menu.getRestaurantId());
			pstmt.setString(2, menu.getItemName());
			pstmt.setString(3, menu.getDescription());
			pstmt.setDouble(4, menu.getPrice());
			pstmt.setBoolean(5, menu.isAvailable());
			pstmt.setString(6, menu.getCategory());
			pstmt.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
			pstmt.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
			pstmt.setTimestamp(9, new Timestamp(System.currentTimeMillis()));
			
			int i = pstmt.executeUpdate();
			
			System.out.println(i+" row added");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	@Override
	public Menu getMenuById(int menuId) {

		Menu menu = null;
		
		try {
			pstmt = con.prepareStatement(GET_BY_ID);
			
			pstmt.setInt(1, menuId);
			
			res = pstmt.executeQuery();
			
			if(res.next())
			{
				menu = new Menu();
				
				menu.setMenuId(res.getInt("menuId"));
				menu.setRestaurantId(res.getInt("restaurantId"));
				menu.setItemName(res.getString("itemName"));
				menu.setDescription(res.getString("description"));
				menu.setPrice(res.getDouble("price"));
				menu.setAvailable(res.getBoolean("isAvailable"));
				menu.setCategory(res.getString("category"));
				menu.setCreatedAt(res.getTimestamp("createdAt"));
				menu.setUpdatedAt(res.getTimestamp("updatedAt"));
				menu.setDeletedAt(res.getTimestamp("deletedAt"));
				
			}
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return menu;
	}
	@Override
	public List<Menu> getAllMenus() {
		
		List<Menu> menus = new ArrayList<>();
		
		try {
			stmt = con.createStatement();
			res = pstmt.executeQuery(GET_ALL);
			
			while(res.next())
			{
				Menu menu = new Menu();
				
				menu.setMenuId(res.getInt("menuId"));
				menu.setRestaurantId(res.getInt("restaurantId"));
				menu.setItemName(res.getString("itemName"));
				menu.setDescription(res.getString("description"));
				menu.setPrice(res.getDouble("price"));
				menu.setAvailable(res.getBoolean("isAvailable"));
				menu.setCategory(res.getString("category"));

				menus.add(menu);
				
			}
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		return menus;
	}
	@Override
	public List<Menu> getMenusByRestaurantId(int restaurantId) {

		List<Menu> menus = new ArrayList<>();
		
		try {
			pstmt = con.prepareStatement(GET_BY_RESTAURANT_ID);
			
			pstmt.setInt(1, restaurantId);
			
			res = pstmt.executeQuery();
			
			while(res.next())
			{
				Menu menu = new Menu();
				
				menu.setMenuId(res.getInt("menuId"));
				menu.setRestaurantId(res.getInt("restaurantId"));
				menu.setItemName(res.getString("itemName"));
				menu.setDescription(res.getString("description"));
				menu.setPrice(res.getDouble("price"));
				menu.setAvailable(res.getBoolean("isAvailable"));
				menu.setCategory(res.getString("category"));
				menu.setImageURL(res.getString("imageURL"));
				
				menus.add(menu);
				
			}
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return menus;
	}
	@Override
	public void updateMenu(Menu menu) {

		try {
			pstmt = con.prepareStatement(UPDATE);
			
			pstmt.setString(1, menu.getItemName());
			pstmt.setString(2, menu.getDescription());
			pstmt.setDouble(3, menu.getPrice());
			pstmt.setBoolean(4, menu.isAvailable());
			pstmt.setString(5, menu.getCategory());
			pstmt.setInt(6, menu.getMenuId());
			
			int i = pstmt.executeUpdate();
			
			System.out.println(i+" menu updated");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	
	@Override
	public void deleteMenu(int menuId) {

		try {
			pstmt = con.prepareStatement(DELETE);
			
			pstmt.setInt(1, menuId);
			
			int i = pstmt.executeUpdate();
			System.out.println(i+" menu deleted");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	
	
}
