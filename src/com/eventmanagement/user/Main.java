package com.eventmanagement.user;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("---------------: User Login :--------------");
		System.out.println("1. Sign up");
		System.out.println("2. Login");
		System.out.println("3. exit");
		System.out.println("Enter your choice: ");
		int choice=sc.nextInt();
		
		switch(choice) {
		case 1:
			Signup.signup();
			break;
		case 2:
			Login.login();
			break;
		case 3:
			System.exit(0);
			break;
		default:
			System.out.println("invalid choice!!!");
			break;
		}
		
		
		sc.close();
		
		
		
		
		

	}

}
