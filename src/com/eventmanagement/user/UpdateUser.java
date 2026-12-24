package com.eventmanagement.user;

import java.util.Scanner;

import com.eventmanagement.DAO.UserDAO;
import com.eventmanagement.DAO.UserDAOImpl;
import com.eventmanagement.DTO.User;

public class UpdateUser {

	public static void update(User user,Scanner sc) {
		UserDAO ud=new UserDAOImpl();
		
		
		System.out.println("Enter the name: ");
		user.setUserName(sc.next());
		System.out.println("Enter the email: ");
		user.setEmail(sc.next());
		if(ud.updateUser(user)) {
			System.out.println("User updated successfully...");
		}else {
			System.err.println("User not updated...");
		}
		
		
		
	}

}
