package com.eventmanagement.user;

import java.util.Scanner;

import com.eventmanagement.DAO.BookingDAO;
import com.eventmanagement.DAO.BookingDAOImpl;
import com.eventmanagement.DAO.EventsDAO;
import com.eventmanagement.DAO.EventsDAOImpl;
import com.eventmanagement.DTO.Booking;
import com.eventmanagement.DTO.Event;

public class CancelBookings {

	public static void cancelBooking(Scanner sc) {
		BookingDAO bd=new BookingDAOImpl();
		Booking b1=new Booking();
		EventsDAO ed=new EventsDAOImpl();
		System.out.println("Enter the booking id to cancel: ");
		b1=bd.getEventById(sc.nextInt());
		Event event=ed.getEventById(b1.getEventId());
		
		if(bd.cancelBooking(b1.getBookingId()) && ed.updateCancelEventSeats(event, b1.getNumberOfSeats())) {
			
			System.out.println("Booking Cancelled!!!");
		}else {
			System.out.println("unable to cancel the bookings");
		}
		
		
	}

}
