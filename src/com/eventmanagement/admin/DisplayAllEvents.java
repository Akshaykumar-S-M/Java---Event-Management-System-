package com.eventmanagement.admin;

import java.util.ArrayList;
import java.util.List;

import com.eventmanagement.DAO.EventsDAO;
import com.eventmanagement.DAO.EventsDAOImpl;
import com.eventmanagement.DTO.Event;

public class DisplayAllEvents {

	public static void viewEvents() {
		// TODO Auto-generated method stub
		EventsDAO ed=new EventsDAOImpl();
		List<Event> events=new ArrayList<>();
		events=ed.getEvents();
		for(Event e:events) {
			System.out.println(e);
		}
		
	}

}
