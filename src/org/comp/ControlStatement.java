package org.comp;

import java.util.Scanner;



public class ControlStatement {
public static void main(String[] args) {
 
	System.out.println("    Welcome to Voters Eligibility Criteria     ");
	Scanner z = new Scanner(System.in);
	
	
	System.out.println("Enter Your Name: ");
	String name = z.nextLine();
	System.out.println("Your Name is : "+name);
	System.out.println("Enter Your Age: ");
	int age = z.nextInt();
	System.out.println("Your Age is: "+age);
			
		if (age>=18) {
		System.out.println("Your are Eligible to Vote");
	}
	else {
		System.out.println("Your are not Eligible to Vote");
	}
			
}

}




