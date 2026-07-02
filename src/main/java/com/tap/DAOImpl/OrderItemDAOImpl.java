package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.OrderItemDAO;
import com.tap.Model.OrderItem;
import com.tap.Utility.DBConnection;

public class OrderItemDAOImpl implements OrderItemDAO{
	
	public static Connection con = DBConnection.getConnection();
	public static PreparedStatement pstmt;
	public static ResultSet res;
	public static Statement stmt;
	
	
	private static final String ADD_QUERY = "insert into orderitem (orderId, menuId, Quantity, itemtotal) "
			+ " values(?,?,?,?)";
	
	private static final String GET_BY_ID= "select * from orderitem where orderId = ?";
	
	private static final String GET_ALL  = "select * from orderitem";
	
	private static final String UPDATE = "update orderitem set menuId=?, Quantity=?, itemtotal=? where orderItemId=?";
	
	private static final String DELETE = "delete from orderitem where menuId = ?";
	
	
	@Override
	public void addOrder(OrderItem orderItem) {

		try {
			pstmt = con.prepareStatement(ADD_QUERY);
			pstmt.setInt(1, orderItem.getOrderId());
			pstmt.setInt(2, orderItem.getMenuId());
			pstmt.setInt(3, orderItem.getQuantity());
			pstmt.setDouble(4, orderItem.getItemTotal());
			
			int i = pstmt.executeUpdate();
			
			System.out.print(i+" row is added");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	@Override
	public OrderItem getOrderItem(int orderItemId) {

		OrderItem item = null;
		
		try {
			pstmt = con.prepareStatement(GET_BY_ID);
			
            pstmt.setInt(1, orderItemId);

            res= pstmt.executeQuery();

            if (res.next()) {

            	item = new OrderItem();
            	
                item.setOrderItemId(res.getInt("OrderItemID"));
                item.setOrderId(res.getInt("OrderID"));
                item.setMenuId(res.getInt("MenuID"));
                item.setQuantity(res.getInt("Quantity"));
                item.setItemTotal(res.getDouble("ItemTotal"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return item;
    }

    @Override
    public List<OrderItem> getAllOrderItems() {

        List<OrderItem> items = new ArrayList<>();

        try (Statement stmt = con.createStatement();
             ResultSet res = stmt.executeQuery(GET_ALL)) {

            while (res.next()) {

                OrderItem item = new OrderItem();

                item.setOrderItemId(res.getInt("OrderItemID"));
                item.setOrderItemId(res.getInt("OrderID"));
                item.setMenuId(res.getInt("MenuID"));
                item.setQuantity(res.getInt("Quantity"));
                item.setItemTotal(res.getDouble("ItemTotal"));

                items.add(item);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return items;
    }

    @Override
    public void updateOrderItem(OrderItem orderItem) {

        try (PreparedStatement pstmt = con.prepareStatement(UPDATE)) {

        	pstmt.setInt(1, orderItem.getMenuId());
        	pstmt.setInt(2, orderItem.getQuantity());
            pstmt.setDouble(3, orderItem.getItemTotal());
            pstmt.setInt(4, orderItem.getOrderItemId());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteOrderItem(int orderItemID) {

        try (PreparedStatement pstmt = con.prepareStatement(DELETE)) {

            pstmt.setInt(1, orderItemID);

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
	
}
