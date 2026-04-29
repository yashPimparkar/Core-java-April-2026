package com.java.core.conditionalstatement;

import java.util.Scanner;

public class ladderifCondition {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter anumber between 0 to 7");
		
		
		int a = sc.nextInt();
		sc.close();
		if (a == 1) {
			System.out.println("One");
			
		}
		else if (a == 2) {
			System.out.println("Two");
						
		}
		else if (a == 3) {
			System.out.println("Three");
			
		}
		else if (a == 4) {
			System.out.println("Four");
			}
		else if (a == 5) {
			System.out.println("Five");}
		else if (a == 6) {
			System.out.println("Six");}
		else   {
			System.out.println("Enter number shoud be less than 7 or more than 0");}
			


	}

}
