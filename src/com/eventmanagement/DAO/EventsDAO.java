package com.eventmanagement.DAO;

import java.util.List;

import com.eventmanagement.DTO.Event;

public interface EventsDAO {
	public boolean addEvent(Event e);
	public Event getEventById(int eid);
	public List<Event> getEvents();
	public boolean updateEvent(Event e);
	public boolean deleteEvent(Event e);
	public int getAvailableSeats(Event e);
	public boolean updateEventSeats(Event event,int seats);
	public boolean updateCancelEventSeats(Event event, int numberOfSeats);
	
	
}
