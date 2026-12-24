package com.eventmanagement.admin;

import java.util.Scanner;

import com.eventmanagement.DAO.EventsDAO;
import com.eventmanagement.DAO.EventsDAOImpl;
import com.eventmanagement.DTO.Event;

public class DeleteEvent {

	public static void deleteEvent(Scanner sc) {
		EventsDAO ed=new EventsDAOImpl();
		Event event=new Event();
		System.out.println("Enter the event id to delete: ");
		event.setEventId(sc.nextInt());
		if(ed.deleteEvent(event)) {
			System.out.println("Event deleted Successfully");
		}else {
			System.err.println("Event not deleted!!!");
		}
		
		
	}

}
