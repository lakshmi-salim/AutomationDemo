package basicjava;

import java.util.Scanner;

public class SingleDimIntArray {

	public static void main(String[] args) {
		//datatype[] arrayrefName = new dataType[array size];
//		int[] nums = new int[5];
		
//		nums[0]=10;
//		nums[1]=20;
//		nums[2]=30;
//		nums[3]=40;
//		nums[4]=50;
//
//		for(int i = 0; i<=4; i++) {
//			System.out.println(nums[i]);
//		}
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array: ");
		int arraySize = sc.nextInt();
		int[] nums = new int[arraySize];
		
		System.out.println("Enter array elements: ");
		for(int i=0; i<=arraySize-1; i++) 
		{
			nums[i] = sc.nextInt();
			
		}
		
		System.out.println("The array elements are: ");
		for(int i=0; i<=arraySize-1; i++) 
		{
			
			System.out.println(nums[i]);
		}
		
		
	}

}
