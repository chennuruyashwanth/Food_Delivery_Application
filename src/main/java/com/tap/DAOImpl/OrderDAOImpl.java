package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.OrderDAO;
import com.tap.Model.Order;
import com.tap.Utility.DBConnection;

public class OrderDAOImpl implements OrderDAO{

	
	public static Connection con = DBConnection.getConnection();
	public static PreparedStatement pstmt;
	public static ResultSet res;
	public static Statement stmt;
	
	@Override
	public int addOrder(Order order) {

		String ADD_ORDER = "insert into ordertable(userId, restaurantId, orderDate, totalAmount, status, paymentMethod) "
				+ " values(?,?,?,?,?,?)";
		
		 int orderId = 0;
		 try {
			pstmt = con.prepareStatement(ADD_ORDER, Statement.RETURN_GENERATED_KEYS);
			
			pstmt.setInt(1, order.getUserId());
			pstmt.setInt(2, order.getRestaurantId());
			pstmt.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
			pstmt.setDouble(4, order.getTotalAmount());
			pstmt.setString(5, order.getStatus());
			pstmt.setString(6, order.getPaymentMethod());
			
			System.out.println("DB Status = " + order.getStatus());
			System.out.println("DB Payment = " + order.getPaymentMethod());
			
			int i = pstmt.executeUpdate();
			System.out.println(i+" row is added");
			res = pstmt.getGeneratedKeys();
			if(res.next())
			{
				orderId = res.getInt(1);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		 return orderId;
	}

	@Override
	public Order getOrder(int orderId) {

		String GET_QUERY = "select * from ordertable where orderId = ?";
		Order order = null;
		
		try {
			pstmt = con.prepareStatement(GET_QUERY);
			pstmt.setInt(1, orderId);
			
			res = pstmt.executeQuery();
			
			while(res.next())
			{
				int orderid = res.getInt("orderId");
				int userId = res.getInt("userId");
				int resId = res.getInt("restaurantId");
				Timestamp orderDate = res.getTimestamp("orderDate");
				double totalAmount = res.getDouble("totalAmount");
				String status = res.getString("status");
				String paymentMethod = res.getString("paymentMethod");
				
				order = new Order(orderid, userId, resId, orderDate, totalAmount, status, paymentMethod);
				
			}
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return order;
	}

	@Override
	public void updateOrder(Order order) {

		String UPDATE_QUERY = "update ordertable set orderId = ?, restaurantId = ?, "
				+ " totalAmount = ?, status = ?, paymentMethod = ? where orderId = ?";
		
		try {
			pstmt = con.prepareStatement(UPDATE_QUERY);
			pstmt.setInt(1, order.getOrderId());
			pstmt.setInt(2, order.getRestaurantId());
			pstmt.setDouble(3, order.getTotalAmount());
			pstmt.setString(4, order.getStatus());
			pstmt.setString(5, order.getPaymentMethod());
			pstmt.setInt(6, order.getOrderId());
			
			int i = pstmt.executeUpdate();
			System.out.println(i+" row Updated");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteOrder(int orderId) {

		String DELETE_QUERY = "delete from ordertable where orderId = ?";
		
		try {
			pstmt = con.prepareStatement(DELETE_QUERY);
			
			pstmt.setInt(1, orderId);
			int i = pstmt.executeUpdate();
			System.out.println(i+" row deleted");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Order> getAllOrders() {

		String SELECT_ALL_ORDERS = "select * from ordertable";
		ArrayList<Order> list = new ArrayList<Order>();
		
		try {
			stmt = con.createStatement();
			
			res = stmt.executeQuery(SELECT_ALL_ORDERS);
			
			while(res.next()){
				int orderId = res.getInt("orderId");
				int userId = res.getInt("userId");
				int restaurantId = res.getInt("restaurantId");
				Timestamp orderDate = res.getTimestamp("orderDate");
				double totalAmount = res.getDouble("totalAmount");
				String status = res.getString("status");
				String paymentMethod = res.getString("paymentMethod");
				
				Order order = new Order(orderId, userId, restaurantId, orderDate, totalAmount, status, paymentMethod);
				
				list.add(order);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return list;
	}
	
	public List<Order> getOrdersByUserId(int userId)
	{
	    List<Order> orders = new ArrayList<>();

	    String query =
	            "SELECT * FROM ordertable WHERE userId=? ORDER BY orderDate DESC";

	    try
	    {
	        pstmt = con.prepareStatement(query);

	        pstmt.setInt(1, userId);

	        ResultSet rs = pstmt.executeQuery();

	        while(rs.next())
	        {
	            Order order = new Order();

	            order.setOrderId(rs.getInt("orderId"));
	            order.setUserId(rs.getInt("userId"));
	            order.setRestaurantId(rs.getInt("restaurantId"));
	            order.setOrderDate(rs.getTimestamp("orderDate"));
	            order.setTotalAmount(rs.getDouble("totalAmount"));
	            order.setStatus(rs.getString("status"));
	            order.setPaymentMethod(rs.getString("paymentMethod"));

	            orders.add(order);
	        }
	    }
	    catch(Exception e)
	    {
	        e.printStackTrace();
	    }

	    return orders;
	}

}
