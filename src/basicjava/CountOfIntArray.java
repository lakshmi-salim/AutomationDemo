package basicjava;

import java.util.Scanner;

public class CountOfIntArray {

	public static void main(String[] args) {
		// Count of +ve, -ve and zeros in integer array
		
		Scanner sc = new Scanner(System.in);
        int pos = 0, neg = 0, zero = 0;
        System.out.println("Enter size of array: ");
        int arrSize=  sc.nextInt();
        int[] arr = new int[arrSize];
        System.out.println("Enter the numbers: ");
        for(int i=0;i<=arrSize-1;i++)
        {
        	arr[i] = sc.nextInt();
        	if(arr[i]>0) {
        		pos++;
        	}
        	else if(arr[i]<0) {
        		neg++;
        	}
        	else {
        		zero++;
        	}
        }
        
        System.out.println("Positive: " + pos);
        System.out.println("Negative: " + neg);
        System.out.println("Zeros: " + zero);

	}

}
