package com.eventmanagement.admin;


import java.util.Scanner;

import com.eventmanagement.DAO.EventsDAO;
import com.eventmanagement.DAO.EventsDAOImpl;
import com.eventmanagement.DTO.Event;

public class SearchEvent {

	public static void searchEvent(Scanner sc) {
		EventsDAO ed=new EventsDAOImpl();
		Event event=null;
		System.out.println("Enter the event id: ");
		int eventId=sc.nextInt();
		event=ed.getEventById(eventId);
		if(event!=null) {
			System.out.println(event);
		}else {
			System.out.println("Event not found");
		}
		
		
		
	}

}
