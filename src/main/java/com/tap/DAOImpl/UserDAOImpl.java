package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.UserDAO;
import com.tap.Model.User;
import com.tap.Utility.DBConnection;

public class UserDAOImpl implements UserDAO{

		public static Connection con = DBConnection.getConnection();
		public static PreparedStatement pstmt;
		public static ResultSet res;
		@Override
		public int addUser(User user) {
			
			String INSERT_QUERY = "insert into user(username,password,email,address,role,createdDate,lastLoginDate)"
					+ "values(?,?,?,?,?,?,?)";
		
			
			try {
				pstmt =con.prepareStatement(INSERT_QUERY);
				
				pstmt.setString(1, user.getUserName());
				pstmt.setString(2, user.getPassword());
				pstmt.setString(3, user.getEmail());
				pstmt.setString(4, user.getAddress());
				pstmt.setString(5, user.getRole());
				pstmt.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
				pstmt.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
				
				int i = pstmt.executeUpdate();
				
				return i;
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
			return 0;
		}

		@Override
		public User getUser(int userId) {
			
			String SELECT_QUERY = "select * from user where userId = ? ";
			
			User user = null;
			
			try {
				pstmt = con.prepareStatement(SELECT_QUERY);
				pstmt.setInt(1, userId);
				res = pstmt.executeQuery();
				
				while(res.next()) {
					int UserId  = res.getInt("userId");
					String userName = res.getString("userName");
					String password = res.getString("password");
					String email = res.getString("email");
					String address = res.getString("address");
					String role = res.getString("role");
					Timestamp createdDate = res.getTimestamp("createdDate");
					Timestamp lastLoginDate = res.getTimestamp("lastLoginDate");
					
					 user = new User(UserId, userName, password, email,address, role, createdDate, lastLoginDate);
					
				}
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
			
			return user;
		}

		@Override
		public void updateUser(User user) {
			String UPDATE_QUERY = "update user set userName = ?, password = ?, email = ?, address = ?, lastLoginDate = ? "
					+ "where userId = ?";
			
			try {
				pstmt = con.prepareStatement(UPDATE_QUERY);
				pstmt.setString(1, user.getUserName());
				pstmt.setString(2, user.getPassword());
				pstmt.setString(3, user.getEmail());
				pstmt.setString(4, user.getAddress());
				pstmt.setTimestamp(5,  new Timestamp(System.currentTimeMillis()));
				pstmt.setInt(6, user.getUserId());
				
				int i = pstmt.executeUpdate();
				System.out.print(i+"rows updated..");
				
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
			
		}

		@Override
		public void deleteUser(int userId) {
			
			String DELETE_QUERY = "delete from user "
					+ "where userId = ?";
			
			try {
				pstmt = con.prepareStatement(DELETE_QUERY);
				
				pstmt.setInt(1, userId);
				
				int i = pstmt.executeUpdate();
				System.out.println(i+"rows affected...");
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
			
		}

		@Override
		public List<User> getAllUsers() {
			
			ArrayList list = new ArrayList<User>();
			
			String SELECT_ALL_QUERY = "select * from user";
			
			try {
				Statement stmt = con.createStatement();
				res = stmt.executeQuery(SELECT_ALL_QUERY);
				
				while(res.next()) {
					int userId = res.getInt("userId");
					String userName = res.getString("userName");
					String password = res.getString("password");
					String email = res.getString("email");
					String address = res.getString("address");
					String role = res.getString("role");
					Timestamp createdDate = res.getTimestamp("createdDate");
					Timestamp lastLoginDate = res.getTimestamp("lastLoginDate");
					
					User user = new User(userId, userName, password, email, address, role, createdDate, lastLoginDate);
					list.add(user);
				}
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
			
			return list;
		}
		
		@Override
		public User getUserByUsername(String username) {
		
			User user = null;
			String sql = "SELECT * FROM User WHERE Username = ? ";
			try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(sql)) {
				pstmt.setString(1, username);
				ResultSet rs = pstmt . executeQuery();
				if (rs.next()) {
					user = new User();
					user. setUserId(rs.getInt("UserID"));
					user.setUserName(rs.getString("Username"));
					user.setPassword(rs.getString("Password")); 
					user.setEmail(rs.getString("Email"));
					user.setAddress(rs.getString("Address"));
					user.setRole(rs.getString("Role"));
				}
				
			} catch (SQLException e) {
				e.printStackTrace(); 
			}
			return user;
		}
}

