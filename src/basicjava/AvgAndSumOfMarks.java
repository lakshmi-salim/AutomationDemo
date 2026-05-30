package basicjava;

import java.util.Scanner;

public class AvgAndSumOfMarks {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter number of Marks to display: ");
		int markSize = sc.nextInt();
		int[] marks = new int[markSize];
		int sum = 0;
		int avg = 0;
		System.out.println("Enter each marks: ");
		for(int i=0;i<=markSize-1;i++)
		{
			marks[i] = sc.nextInt();
		}
		
		
		for(int i=0;i<=markSize-1;i++)
		{
			sum += marks[i]; 
			avg = sum/markSize;
		}

		System.out.println("The sum is: "+sum);
		System.out.println("The avg is: "+avg);
	}

}
