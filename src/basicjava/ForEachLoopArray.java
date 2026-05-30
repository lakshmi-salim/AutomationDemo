package basicjava;

import java.util.Scanner;

public class ForEachLoopArray {

	public static void main(String[] args) {
		// Example of For Each loop Array
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array Size: ");
		int arSize = sc.nextInt();
		sc.nextLine(); // consume leftover newline
		String[] names = new String[arSize];
		System.out.println("Enter the names: ");
		
		for(int i=0; i<arSize;i++)
		{
			names[i]=sc.nextLine();
		}
		
		//for Each loop
		//Syntax: for(dataType tempVariable : arrayRefName)
		
		for(String temp:names)
		{
			System.out.println(temp);
		}

	}

}
