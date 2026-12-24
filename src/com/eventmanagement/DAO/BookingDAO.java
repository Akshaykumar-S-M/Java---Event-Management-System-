package com.eventmanagement.DAO;

import java.util.List;

import com.eventmanagement.DTO.Booking;

public interface BookingDAO {
	public boolean bookEvent(Booking b);
	public Booking getEventById(int bid);
	public List<Booking> getAllBooking();
	public List<Booking> getBookingByUserId(int uid);
	public boolean cancelBooking(int bid);

}
