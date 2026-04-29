package com.java.core.conditionalstatement;

import java.util.Scanner;

public class DayFinder {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the number between 0 to 7");
	int input = sc.nextInt();
	if (input == 1 ) {
		System.out.println("MONDAY");
			}
	else if (input == 2) {
		System.out.println("TUESDAY");
			}
	else if (input == 3) {
		System.out.println("WENESDAY");
			}
	else if (input == 4) {
		System.out.println("THURSDAY");
			}
	else if (input == 5){
		System.out.println("FRIDAY");
			}
	else if (input == 6) {
		System.out.println("FRIDAY");
			}
	else if (input == 7) {
		System.out.println("Saturday");
				}
	else if (input == 8) {
		System.out.println("Sunday");
			}
	else {
		System.out.println("Enter vaild Data");
	}

	}

}
