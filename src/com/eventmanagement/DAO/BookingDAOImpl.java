package com.eventmanagement.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.eventmanagement.DTO.Booking;
import com.eventmanagement.dbconnection.DBConnection;

public class BookingDAOImpl implements BookingDAO{

	@Override
	public boolean bookEvent(Booking b) {
		Connection con=null;
		PreparedStatement ps=null;
		String query="insert into booking values(0,?,?,SYSDATE(),?,?,?)";
		int res=0;
		
		try {
			con=DBConnection.getConnect();
			ps=con.prepareStatement(query);
			ps.setInt(1, b.getUserId());
			ps.setInt(2, b.getEventId());
//			ps.setString(3, b.getBookingDate());
			ps.setInt(3, b.getNumberOfSeats());
			ps.setDouble(4, b.getTotalAmount());
			ps.setString(5, b.getStatus());
			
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
	public Booking getEventById(int bid) {
		
		Connection con=null;
		PreparedStatement ps=null;
		String query="select * from booking where booking_id=?";
		ResultSet rs=null;
		Booking b1=null;
		
		
		try {
			con=DBConnection.getConnect();
			ps=con.prepareStatement(query);
			ps.setInt(1, bid);
			rs=ps.executeQuery();
			while(rs.next()) {
				b1=new Booking();
				b1.setBookingId(rs.getInt(1));
				b1.setUserId(rs.getInt(2));
				b1.setEventId(rs.getInt(3));
				b1.setBookingDate(rs.getString(4));
				b1.setNumberOfSeats(rs.getInt(5));
				b1.setTotalAmount(rs.getDouble(6));
				b1.setStatus(rs.getString(7));
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return b1;
	}

	@Override
	public List<Booking> getAllBooking() {
		Connection con=null;
		PreparedStatement ps=null;
		String query="select * from booking";
		ResultSet rs=null;
		Booking b1=null;
		List<Booking> bookings=new ArrayList<>();
		
		try {
			con=DBConnection.getConnect();
			ps=con.prepareStatement(query);
			
			rs=ps.executeQuery();
			while(rs.next()) {
				b1=new Booking();
				b1.setBookingId(rs.getInt(1));
				b1.setUserId(rs.getInt(2));
				b1.setEventId(rs.getInt(3));
				b1.setBookingDate(rs.getString(4));
				b1.setNumberOfSeats(rs.getInt(5));
				b1.setTotalAmount(rs.getDouble(6));
				b1.setStatus(rs.getString(7));
				bookings.add(b1);
			}
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		
		return bookings;
	}

	@Override
	public List<Booking> getBookingByUserId(int uid) {
		Connection con=null;
		PreparedStatement ps=null;
		String query="select * from booking where user_id=?";
		ResultSet rs=null;
		Booking b1=null;
		List<Booking> bookings=new ArrayList<>();
		
		try {
			con=DBConnection.getConnect();
			ps=con.prepareStatement(query);
			ps.setInt(1, uid);
			rs=ps.executeQuery();
			while(rs.next()) {
				b1=new Booking();
				b1.setBookingId(rs.getInt(1));
				b1.setUserId(rs.getInt(2));
				b1.setEventId(rs.getInt(3));
				b1.setBookingDate(rs.getString(4));
				b1.setNumberOfSeats(rs.getInt(5));
				b1.setTotalAmount(rs.getDouble(6));
				b1.setStatus(rs.getString(7));
				bookings.add(b1);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return bookings;
	}

	@Override
	public boolean cancelBooking(int bid) {
		Connection con=null;
		PreparedStatement ps=null;
		String query="delete from booking where booking_id=?";
		int res=0;
		
		try {
			con=DBConnection.getConnect();
			ps=con.prepareStatement(query);
			ps.setInt(1, bid);
			res=ps.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(res>0)
			return true;
		return false;
	}

}
