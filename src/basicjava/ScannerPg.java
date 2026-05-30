package basicjava;

import java.util.Scanner;

public class ScannerPg {

	public static void main(String[] args) {
		// Scanner Class Problems
		
		//add two numbers
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter two numbers : ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		int sum = a+b;
		System.out.println(sum);
		
		
		//print FullName
		
		System.out.println("Enter First Name: ");
		String fName = sc.next();
		System.out.println("Enter Last Name: ");
		String lName = sc.next();
		System.out.println("Full Name is "+fName+" "+lName);
		sc.nextLine();
		System.out.println("Enter course name");
		String course = sc.nextLine();
		System.out.println(course);
		
		System.out.println("Enter a string: ");
		char c = sc.next().charAt(2);
		System.out.println(c);
		

	}

}
