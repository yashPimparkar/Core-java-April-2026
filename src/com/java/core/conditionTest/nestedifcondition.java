package com.java.core.conditionTest;

public class nestedifcondition {
	
	public static void main(String[] args) {
		
		int a  = 12;
		// condition ---> in number is divisble by 2 or 3 then is it good number
		
		if(a % 2 == 0) {
			System.out.println("number is divisible by 2 ");
			
			if(a % 3 == 0) {
				System.out.println("it is divisible by 3 ");
			}
		}
		 
		
	}
	


}
