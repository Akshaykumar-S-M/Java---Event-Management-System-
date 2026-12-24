package com.eventmanagement.DAO;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


import com.eventmanagement.DTO.User;
import com.eventmanagement.dbconnection.DBConnection;

public class UserDAOImpl implements UserDAO {

	@Override
	public boolean insertUser(User u) {
		
		Connection con=null;
		PreparedStatement ps=null;
		String query="Insert into User values(0,?,?,?,?)";
		int res=0;
		try {
			con=DBConnection.getConnect();
			ps=con.prepareStatement(query);
			ps.setString(1, u.getUserName());
			ps.setString(2, u.getPhone());
			ps.setString(3, u.getEmail());
			ps.setString(4, u.getPassword());
			res=ps.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(res>0)
			return true;
		
		return false;
	}

	@Override
	public boolean updateUser(User u) {
		Connection con=null;
		PreparedStatement ps=null;
		String query="update user set user_name=?, user_email=? where user_id=?";
		int res=0;
		try {
			con=DBConnection.getConnect();
			ps=con.prepareStatement(query);
			ps.setString(1, u.getUserName());
			ps.setString(2, u.getEmail());
			ps.setInt(3, u.getUserId());
			
			res=ps.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(res>0)
			return true;
		
		
		return false;
	}

	@Override
	public User getUserDetails(String phone, String password) {
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		User user=null;
		String query="Select * from User where user_phone=? and user_password=?";
		
		try {
			con=DBConnection.getConnect();
			ps=con.prepareStatement(query);
			ps.setString(1, phone);
			ps.setString(2, password);
			rs=ps.executeQuery();
			while(rs.next()) {
				user=new User();
				user.setUserId(rs.getInt("user_id"));
				user.setUserName(rs.getString("user_name"));
				user.setPhone(rs.getString("user_phone"));
				user.setEmail(rs.getString("user_email"));
				user.setPassword(rs.getString("user_password"));
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		return user;
	}

	@Override
	public boolean deleteUser(int uid) {
		
		return false;
	}
	

}
