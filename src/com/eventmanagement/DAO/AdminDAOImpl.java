package com.eventmanagement.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.eventmanagement.DTO.Admin;

import com.eventmanagement.dbconnection.DBConnection;

public class AdminDAOImpl implements AdminDAO {

	@Override
	public boolean registerAdmin(Admin admin) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Admin getAdmin(String phone, String password) {
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		Admin admin=null;
		String query="Select * from admin where admin_phone=? and admin_password=?";
		
		try {
			con=DBConnection.getConnect();
			ps=con.prepareStatement(query);
			ps.setString(1, phone);
			ps.setString(2, password);
			rs=ps.executeQuery();
			while(rs.next()) {
				admin=new Admin();
				admin.setAdminId(rs.getInt("admin_id"));
				admin.setAdminName(rs.getString("admin_name"));
				admin.setPhone(rs.getString("admin_phone"));
				admin.setEmail(rs.getString("admin_email"));
				admin.setPassword(rs.getString("admin_password"));
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return admin;
	}

	@Override
	public Admin getAdminById(int adminId) {
		// TODO Auto-generated method stub
		return null;
	}

}
