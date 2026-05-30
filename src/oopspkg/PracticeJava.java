package oopspkg;

import java.util.Scanner;

public class PracticeJava {

	public static void main(String[] args) {
		// mult table of 5
		
		for(int i=1; i<=5; i++) {
			System.out.println("5 x "+i+" = "+5*i);
		}
		
		//avg of 10 nos:
		
		Scanner sc = new Scanner(System.in);
//		int num = 10;
//		int sum = 0;
//		
//		for(int i=0; i<=9;i++)
//		{
//			sum += sc.nextInt();
//		}
//		
//		int avg = sum/num;
//		System.out.println(avg);
		
		
		//reverse of a number:
		
		int n = 123456;
		int rem = 0;
		int rev = 0;
		while(n>0)
		{
			rem = n%10;
			rev = rev*10+rem;
			n= n/10;
		}
		System.out.println(rev);

		
		//vowel count
//		System.out.println("enter a word..");
//		String word = sc.nextLine();
//		int vowel = 0;
//		word.charAt(n)
//		
//		for(char temp:word) {
//			
//		}
		
		
		//positive,-ve, zero counts:
		int pos =0,neg=0,zeros=0;
		System.out.println("Enter arr size:");
		int arrSize= sc.nextInt();
		int[] arr = new int[arrSize];
		
		for(int i=0; i<=arrSize-1;i++)
		{
			arr[i] = sc.nextInt();
			if(arr[i]>0) 
				{
				pos++;
				}
			else if(arr[i]<0)
			{
				neg++;
			}
			else
			{
				zeros++;
			}
			
		}
		System.out.println("pos"+pos);
		System.out.println("neg"+neg);
		System.out.println("zero"+zeros);

		
		
	}

}
