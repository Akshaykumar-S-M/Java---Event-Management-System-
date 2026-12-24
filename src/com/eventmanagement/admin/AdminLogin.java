package com.eventmanagement.admin;

import java.util.Scanner;

import com.eventmanagement.DAO.AdminDAO;
import com.eventmanagement.DAO.AdminDAOImpl;
import com.eventmanagement.DTO.Admin;
import com.eventmanagement.user.DisplayBookedEvents;


public class AdminLogin {

	public static void login(Scanner sc) {
		AdminDAO adminDao=new AdminDAOImpl();
		Admin admin=null;
		sc.nextLine();
		System.out.println("Enter Phone No:");
		String Phone=sc.nextLine();
		System.out.println("Enter Password");
		String password=sc.nextLine();
		admin=adminDao.getAdmin(Phone, password);
		if(admin!=null) {
			System.out.println("Admin Logged in successfull ");
			
			while(true) {
				System.out.println("1. View Profile");
				System.out.println("2. Create Event");
				System.out.println("3. Search Event");
				System.out.println("4. Update Event");
				System.out.println("5. View All Events");
				System.out.println("6. Delete Event");
				System.out.println("7. View All Bookings");
				
				System.out.println("8. Log out");
				System.out.println("Enter your choice: ");
				int choice=sc.nextInt();
				switch(choice) {
				case 1:
					System.out.println(admin);
					break;
				case 2:
					CreateEvent.createEvent(sc);
					break;
				case 3:
					SearchEvent.searchEvent(sc);
					break;
				case 4:
					UpdateEvent.updateEvent(sc);
					break;
				case 5:
					DisplayAllEvents.viewEvents();
					break;
				case 6:
					DeleteEvent.deleteEvent(sc);
					break;
				case 7:
					DisplayBookedEvents.getBookedEvents();
					break;
					
				case 8:
					System.exit(0);
					break;
				default:
					System.out.println("Invalid choice");
					break;
					
				
				}
				
			}
			
		}else {
			System.err.println("Admin login failed!");
			
		}
		
		
		
		
	}

}
