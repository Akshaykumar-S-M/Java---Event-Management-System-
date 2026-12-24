package com.eventmanagement.admin;

import java.util.Scanner;

public class MainAdmin {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("---------------: Admin Page :--------------");
		
		System.out.println("1. Login");
		System.out.println("2. Exit");
		System.out.println("Enter your choice: ");
		int choice=sc.nextInt();
		switch(choice) {
		case 1:
			AdminLogin.login(sc);
			break;
		case 2:
			System.exit(0);
			break;
		default:
			System.err.println("Invalid Choice!");
			break;
		}
		
		
		sc.close();
	}

}
