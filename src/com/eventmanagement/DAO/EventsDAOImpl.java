package com.eventmanagement.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.eventmanagement.DTO.Event;
import com.eventmanagement.dbconnection.DBConnection;

public class EventsDAOImpl implements EventsDAO{

	@Override
	public boolean addEvent(Event e) {
		Connection con=null;
		PreparedStatement ps=null;
		int res=0;
		String query="Insert into event values(0,?,?,?,?,?,?,?,?)";
		try {
			con=DBConnection.getConnect();
			ps=con.prepareStatement(query);
			ps.setString(1, e.getEventName());
			ps.setString(2, e.getDescription());
			ps.setString(3, e.getDateTime());
			ps.setString(4, e.getVenue());
			ps.setDouble(5, e.getPrice());
			ps.setInt(6, e.getTotalSeats());
			ps.setInt(7, e.getBookedSeats());
			ps.setInt(8, e.getAvailableSeats());
			res=ps.executeUpdate();
			
			
			
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		if(res>0) {
			return true;
		}
		return false;
	}

	@Override
	public Event getEventById(int eid) {
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		Event event=null;
		
		String query="Select * from event where event_id=?";
		
		try {
			con=DBConnection.getConnect();
			ps=con.prepareStatement(query);
			ps.setInt(1, eid);
			rs=ps.executeQuery();
			while(rs.next()) {
				event=new Event();
				event.setEventId(rs.getInt("event_id"));
				event.setEventName(rs.getString("event_name"));
				event.setDescription(rs.getString("event_description"));
				event.setDateTime(rs.getString("event_date"));
				event.setVenue(rs.getString("event_venue"));
				event.setPrice(rs.getDouble("event_price"));
				event.setTotalSeats(rs.getInt("event_total_seats"));
				event.setBookedSeats(rs.getInt("event_booked_seats"));
				event.setAvailableSeats(rs.getInt("event_available_seats"));
				
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return event;
	}

	@Override
	public List<Event> getEvents() {
		Connection con=null;
		PreparedStatement ps=null;
		String query="Select * from event";
		ResultSet rs=null;
		
		List<Event> events= new ArrayList<>();
		Event event=null;
		
		
		try {
			con=DBConnection.getConnect();
			ps=con.prepareStatement(query);
			rs=ps.executeQuery();
			
			while(rs.next()) {
				event=new Event();
				event.setEventId(rs.getInt("event_id"));
				event.setEventName(rs.getString("event_name"));
				event.setDescription(rs.getString("event_description"));
				event.setDateTime(rs.getString("event_date"));
				event.setVenue(rs.getString("event_venue"));
				event.setPrice(rs.getDouble("event_price"));
				event.setTotalSeats(rs.getInt("event_total_seats"));
				event.setBookedSeats(rs.getInt("event_booked_seats"));
				event.setAvailableSeats(rs.getInt("event_available_seats"));
				events.add(event);
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return events;
	}

	@Override
	public boolean updateEvent(Event e) {
		
		Connection con=null;
		PreparedStatement ps=null;
		int res=0;
		String query="Update event set event_name=?, event_description=?,event_date=?,"
				+ " event_venue=?,event_price=?,event_total_seats=? where event_id=?";
		
		try {
			con=DBConnection.getConnect();
			ps=con.prepareStatement(query);
			
			ps.setString(1, e.getEventName());
			ps.setString(2, e.getDescription());
			ps.setString(3, e.getDateTime());
			ps.setString(4, e.getVenue());
			ps.setDouble(5, e.getPrice());
			ps.setInt(6, e.getTotalSeats());
			ps.setInt(7, e.getEventId());
			
			res=ps.executeUpdate();
			
			
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		if(res>0) {
			return true;
		}
		
		return false;
	}

	@Override
	public boolean deleteEvent(Event e) {
		Connection con=null;
		PreparedStatement ps=null;
		int res=0;
		String query="delete from event where event_id=?";
		
		try {
			con=DBConnection.getConnect();
			ps=con.prepareStatement(query);
			ps.setInt(1, e.getEventId());
			
			res=ps.executeUpdate();
			
			
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		if(res>0) {
			return true;
		}
		
		return false;
	}

	@Override
	public int getAvailableSeats(Event e) {
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet  rs=null;
		String query="select event_available_seats from event where event_id=?";
		int available_Seats=0;
		
		try {
			con=DBConnection.getConnect();
			ps=con.prepareStatement(query);
			ps.setInt(1, e.getEventId());
			
			rs=ps.executeQuery();
			while(rs.next()) {
				available_Seats=rs.getInt(1);
			}
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		return available_Seats;
	}

	@Override
	public boolean updateEventSeats(Event event,int seats) {
		Connection con=null;
		PreparedStatement ps=null;
		int res=0;
		String query="update event set event_booked_seats=?,event_available_seats=? where event_id=?";
		
		
		try {
			con=DBConnection.getConnect();
			ps=con.prepareStatement(query);
			ps.setInt(1, event.getBookedSeats()+seats);
			ps.setInt(2, event.getAvailableSeats()-seats);
			ps.setInt(3, event.getEventId());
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
	public boolean updateCancelEventSeats(Event event, int seats) {
		Connection con=null;
		PreparedStatement ps=null;
		int res=0;
		String query="update event set event_booked_seats=?,event_available_seats=? where event_id=?";
		
		
		try {
			con=DBConnection.getConnect();
			ps=con.prepareStatement(query);
			ps.setInt(1, event.getBookedSeats()-seats);
			ps.setInt(2, event.getAvailableSeats()+seats);
			ps.setInt(3, event.getEventId());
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
