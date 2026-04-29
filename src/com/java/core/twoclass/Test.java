package com.java.core.twoclass;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter First name : ");
		String fname = sc.next();
		System.out.println("Enter Last name : ");
		String lname = sc.next();

		System.out.println("Enter Birth of year:");
		int year = sc.nextInt();

		UsernameGenerator generator = new UsernameGenerator();
		String username = generator.getUsername(fname, lname , year);

		System.out.println("Username is :  " + username);

	}

}
