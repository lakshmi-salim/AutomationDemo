package basicjava;

import java.util.Scanner;

public class BasicStrArray {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number of fruits: ");
		int numOfFruits = sc.nextInt();
		String[] fruits = new String[numOfFruits];
		
		System.out.println("Enter fruits: ");
		
		for(int i=0; i<numOfFruits; i++)
		{
			fruits[i] = sc.next();
		}
		
		System.out.println("Fruits array : ");
		
		for(int i=0; i<numOfFruits; i++)
		{
			System.out.println(fruits[i]);
		}

	}

}
