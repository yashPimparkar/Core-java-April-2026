package com.java.core.scanner;

import com.java.core.Scanner;

public class Calculator {
	public static void main(String[] args) {
		
		
        Scanner sc = new Scanner(System.in);

		
		System.out.println("Enter value of a : " );
		
		int a = sc.nextInt();
		System.out.println("enter the value of b : ");
		int b = sc.nextInt();
		int sum = a + b;
		System.out.println(" Sum is : " + sum);
		int sub = a-b;
		System.out.println(" Subsraction is : " + sub);
		int mul = a*b;
		System.out.println("Multiplication is :" +mul);
		int div= a/b;
		System.out.println("division is : "+div);
		
	}

}

	}

}

	}

}
