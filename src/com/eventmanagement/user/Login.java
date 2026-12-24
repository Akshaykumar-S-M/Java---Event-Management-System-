package com.eventmanagement.user;

import java.util.Scanner;

import com.eventmanagement.DAO.UserDAO;
import com.eventmanagement.DAO.UserDAOImpl;
import com.eventmanagement.DTO.User;
import com.eventmanagement.admin.DisplayAllEvents;


public class Login {

	public static void login() {
		
		UserDAO ud=new UserDAOImpl();
		User user=null;
		int choice=0;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Phone: ");
		String phone=sc.next();
		
		System.out.println("Enter the Password");
		String password=sc.next();
		
		user=ud.getUserDetails(phone, password);
		if(user!=null) {
			System.out.println("Login successfull!");
			System.out.println();
			while(true) {
				System.out.println("1. View Profile");
				System.out.println("2. Update Profile");
				System.out.println("3. View All Events");
				System.out.println("4. Book an event");
				System.out.println("5. Show all booked events");
				System.out.println("6. Cancel Event");
				System.out.println("7. Exit");
				System.out.println("Enter your choice: ");
				if(sc.hasNext())
					choice = sc.nextInt();
				switch(choice) {
				case 1:
					System.out.println(user);
					break;
				case 2:
					UpdateUser.update(user,sc);
					break;
				case 3:
					DisplayAllEvents.viewEvents();
					break;
				case 4:
					BookEvent.bookEvent(user,sc);
					break;
				case 5:
					DisplayBookedEvents.getBookedEvents(user);
					break;
				case 6:
					CancelBookings.cancelBooking(sc);
					break;
				case 7:
					System.exit(0);
					break;
				default:
					System.err.println("invalid choice...");
					break;
				}
			}
				
			
		}else {
			System.err.println("Login Failed!");
		}
		
		
		
		
		
		
		
	}

}
