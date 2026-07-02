package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.RestaurantDAO;
import com.tap.Model.Restaurant;
import com.tap.Utility.DBConnection;

public class RestaurantDAOImpl implements RestaurantDAO{
	

	public static Connection con = DBConnection.getConnection();
	public static PreparedStatement pstmt;
	public static ResultSet res;
	public static Statement stmt;
	

	@Override
	public void addRestaurant(Restaurant restaurant) {

		String ADD_QUERY = "insert into restaurant(name, cuisineType, deliveryTime, address, rating, isActive) "
				+ " values(?,?,?,?,?,?)";
		
		try {
			pstmt = con.prepareStatement(ADD_QUERY);
			
			pstmt.setString(1, restaurant.getName());
			pstmt.setString(2, restaurant.getCuisineType());
			pstmt.setInt(3, restaurant.getDeliveryTime());
			pstmt.setString(4, restaurant.getAddress());
			pstmt.setDouble(5, restaurant.getRating());
			pstmt.setBoolean(6, restaurant.isActive());
			
			int i = pstmt.executeUpdate();
			System.out.println(i+" row is added");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	@Override
	public Restaurant getRestaurant(int restaurantId) {

		String GET_QUERY = "select * from restaurant where restaurantId = ?";
		Restaurant restaurant = null;
		
		try {
			pstmt = con.prepareStatement(GET_QUERY);
			pstmt.setInt(1, restaurantId);
			
			res = pstmt.executeQuery();
			
			while(res.next()) {
				int resId = res.getInt("restaurantId");
				String name = res.getString("name");
				String cuisineType = res.getString("cuisineType");
				int deliveryTime = res.getInt("deliveryTime");
				String address = res.getString("address");
				double rating = res.getDouble("rating");
				boolean isActive = res.getBoolean("isActive");
				String imageURL = res.getString("imageURL");
				
				restaurant  = new Restaurant(resId, name, cuisineType, deliveryTime, address, rating, isActive, imageURL);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return restaurant;
	}
	@Override
	public void updateRestaurant(Restaurant restaurant) {

		String UPDATE_QUERY = "update Restaurant set name = ?, cuisineType = ?, deliveryTime = ?, address = ?, "
				+ " rating = ?, isActive = ? where restaurantId = ?";
		
		try {
			pstmt = con.prepareStatement(UPDATE_QUERY);
			pstmt.setString(1, restaurant.getName());
			pstmt.setString(2, restaurant.getCuisineType());
			pstmt.setInt(3, restaurant.getDeliveryTime());
			pstmt.setString(4, restaurant.getAddress());
			pstmt.setDouble(5, restaurant.getRating());
			pstmt.setBoolean(6, restaurant.isActive());
			pstmt.setInt(7, restaurant.getRestaurantId());
			
			int i = pstmt.executeUpdate();
			System.out.println(i+" row updated");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	@Override
	public void deleteRestaurant(int restaurantID) {

		String DELETE_QUERY = "delete from restaurant where restaurantId = ?";
		
		try {
			pstmt = con.prepareStatement(DELETE_QUERY);
			
			pstmt.setInt(1, restaurantID);
			int i = pstmt.executeUpdate();
			System.out.println(i+" row deleted");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	@Override
	public List<Restaurant> getAllRestaurants() {

		
		String SELECT_ALL_QUERY = "select * from restaurant";
		List<Restaurant> list = new ArrayList<Restaurant>();
		
		try {
			stmt = con.createStatement();
			
			res = stmt.executeQuery(SELECT_ALL_QUERY);
			
			while(res.next()) {
				int resId = res.getInt("restaurantId");
				String name = res.getString("name");
				String cuisineType = res.getString("cuisineType");
				int deliveryTime = res.getInt("deliveryTime");
				String address = res.getString("address");
				double rating = res.getDouble("rating");
				boolean isActive = res.getBoolean("isActive");
				String imageURL = res.getString("imageURL");
				
				Restaurant restaurant  = new Restaurant(resId, name, cuisineType, deliveryTime, address, rating, isActive, imageURL);
				
				list.add(restaurant);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return list;
	}
	
	public List<Restaurant> searchRestaurants(String keyword) {

	    List<Restaurant> list = new ArrayList<>();

	    String query =
	        "SELECT * FROM restaurant " +
	        "WHERE name LIKE ? " +
	        "OR cuisineType LIKE ?";

	    try {

	        PreparedStatement pstmt =
	                con.prepareStatement(query);

	        String search = "%" + keyword + "%";

	        pstmt.setString(1, search);
	        pstmt.setString(2, search);

	        ResultSet rs = pstmt.executeQuery();

	        while(rs.next()) {

	            Restaurant restaurant =
	                new Restaurant(
	                    rs.getInt("restaurantId"),
	                    rs.getString("name"),
	                    rs.getString("cuisineType"),
	                    rs.getInt("deliveryTime"),
	                    rs.getString("address"),
	                    rs.getDouble("rating"),
	                    rs.getBoolean("isActive"),
	                    rs.getString("imageURL")
	                );

	            list.add(restaurant);
	        }

	    } catch(Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}
	
}
