package com.eventmanagement.user;

import java.util.Scanner;

import com.eventmanagement.DAO.BookingDAO;
import com.eventmanagement.DAO.BookingDAOImpl;
import com.eventmanagement.DAO.EventsDAO;
import com.eventmanagement.DAO.EventsDAOImpl;
import com.eventmanagement.DTO.Booking;
import com.eventmanagement.DTO.Event;
import com.eventmanagement.DTO.User;

public class BookEvent {

	public static void bookEvent(User user, Scanner sc) {
		Booking b1=new Booking();
		Event event=new Event();
		EventsDAO ed=new EventsDAOImpl();
		BookingDAO bd=new BookingDAOImpl();
				
		System.out.println("Enter the Event id: ");
		event.setEventId(sc.nextInt());
		event=ed.getEventById(event.getEventId());
		b1.setEventId(event.getEventId());
		b1.setUserId(user.getUserId());
		b1.setBookingDate("sysdate()");
		System.out.println("Enter the Number of Seats");
		int seats=sc.nextInt();
		if(seats>10) {
			System.err.println("user can book maximum 10 seats only!!!");
			return;
		}
		
		
		b1.setNumberOfSeats(seats);
		if(event.getAvailableSeats()>=b1.getNumberOfSeats()) {
			b1.setTotalAmount(b1.getNumberOfSeats()*event.getPrice());
			b1.setStatus("Booked");	
		
		
			if(bd.bookEvent(b1) && ed.updateEventSeats(event,b1.getNumberOfSeats())){
				
				System.out.println("Booked Successfully");
			}else {
				System.out.println("Unable to book");
			}
		}else if(ed.getAvailableSeats(event)==0){
			System.out.println("Bookings are full!!!");
		}else {
			System.out.println("Only " +event.getAvailableSeats() +" seats are left");
		}
		
		
	}

}
