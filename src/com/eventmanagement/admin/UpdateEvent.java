package com.eventmanagement.admin;

import java.util.Scanner;

import com.eventmanagement.DAO.EventsDAO;
import com.eventmanagement.DAO.EventsDAOImpl;
import com.eventmanagement.DTO.Event;

public class UpdateEvent {

	public static void updateEvent(Scanner sc) {
		EventsDAO ed=new EventsDAOImpl();
		Event event=new Event();
		System.out.println("Enter the Event Id to Update: ");
		event.setEventId(sc.nextInt());
		sc.nextLine();
		System.out.println("Enter the Event name: ");
		event.setEventName(sc.nextLine());
		System.out.println("Enter Event Description: ");
		event.setDescription(sc.nextLine());
		System.out.println("Enter the event date (YYYY-MM-DD HH:MM:SS): ");
		event.setDateTime(sc.nextLine());
		System.out.println("Enter the Venue: ");
		event.setVenue(sc.nextLine());
		System.out.println("Enter the price: ");
		event.setPrice(sc.nextDouble());
		System.out.println("Enter the total seats: ");
		event.setTotalSeats(sc.nextInt());
		
		if(ed.updateEvent(event)) {
			System.out.println("Event Updated Successfully");
		}else {
			System.err.println("Event Not Updated!");
		}
		
		
		
		
		
		
	}

}
