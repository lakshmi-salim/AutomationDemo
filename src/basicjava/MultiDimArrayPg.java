package basicjava;

import java.util.Scanner;

public class MultiDimArrayPg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Row Size: ");
		int row = sc.nextInt();
		
		System.out.println("Enter Column Size: ");
		int col = sc.nextInt();
		
		int[][] arr = new int[row][col];
		
		System.out.println("Enter array elements: ");
		for(int i=0;i<=row-1;i++)
		{
			for(int j=0;j<=col-1;j++)
			{
				arr[i][j] = sc.nextInt();
			}
		}
		for(int i=0;i<=row-1;i++)
		{
			for(int j=0;j<=col-1;j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		
		
		
	}

}
