package com.eventmanagement.user;

import java.util.ArrayList;
import java.util.List;

import com.eventmanagement.DAO.BookingDAO;
import com.eventmanagement.DAO.BookingDAOImpl;
import com.eventmanagement.DTO.Booking;
import com.eventmanagement.DTO.User;

public class DisplayBookedEvents {

	public static void getBookedEvents(User user) {
		BookingDAO bd=new BookingDAOImpl();
		List<Booking> bookings =new ArrayList<>();
		bookings=bd.getBookingByUserId(user.getUserId());
		if(bookings.size()==0) {
			System.out.println("There are no bookings found!!!");
		}
		for(Booking b1:bookings) {
			System.out.println(b1);
		}
	}
	
	public static void getBookedEvents() {
		BookingDAO bd=new BookingDAOImpl();
		List<Booking> bookings =new ArrayList<>();
		bookings=bd.getAllBooking();
		if(bookings.size()==0) {
			System.out.println("There are no bookings found!!!");
		}
		for(Booking b1:bookings) {
			System.out.println(b1);
		}
	}

}
