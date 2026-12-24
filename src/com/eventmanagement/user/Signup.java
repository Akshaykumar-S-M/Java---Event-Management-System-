package com.eventmanagement.user;

import java.util.Scanner;

import com.eventmanagement.DAO.UserDAO;
import com.eventmanagement.DAO.UserDAOImpl;
import com.eventmanagement.DTO.User;

public class Signup{

	public static void signup() {
		Scanner sc=new Scanner(System.in);
		User user=new User();
		UserDAO ud=new UserDAOImpl();
		
		System.out.println("Enter the Name:");
		user.setUserName(sc.next());
		
		System.out.println("Enter the Phone No:");
		user.setPhone(sc.next());
		
		
		System.out.println("Enter the Email:");
		user.setEmail(sc.next());
		
		System.out.println("Enter the Password:");
		String password=sc.next();
		
		System.out.println("Confirm Password:");
		String confirmpw=sc.next();
		
		if(password.equals(confirmpw)) {
			user.setPassword(password);
			if(ud.insertUser(user)) {
				System.out.println("Sign up successfull!");
			}else {
				System.err.println("Sign up failed!");
			}
		}else {
			System.err.println("Password Missmatch!");
		}
		
		
		
		
		
		sc.close();
	}
	
	

}
