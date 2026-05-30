package basicjava;

import java.util.Scanner;

public class BasicJavaPgms {

	public static void main(String[] args) {
		// Modify value using unary operator
		
		int num = 12;
        num++; // or ++num
        System.out.println(num);
        
        
        // Compare a and b (boolean output)
        
        int a = 1000, b = 570;
        System.out.println(a > b);
        System.out.println(a < b);
        System.out.println(a == b);
        
        
        // Multiplication table of 6
        
        for(int i = 1; i <= 10; i++) {
            System.out.println("6 x " + i + " = " + (6 * i));
        }
        
        
        
        // Sum of first 10 natural numbers
        
        int sum = 0;
        for(int i = 1; i <= 10; i++) {
            sum += i;
        }
        System.out.println(sum);
        
        
        
        // Sum of even and odd numbers
        
        Scanner sc = new Scanner(System.in);
        int n, even = 0, odd = 0;

        System.out.println("Enter count:");
        n = sc.nextInt();

        for(int i = 0; i < n; i++) {
            int nums = sc.nextInt();
            if(nums % 2 == 0) even += nums;
            else odd += nums;
        }

        System.out.println("Even sum: " + even);
        System.out.println("Odd sum: " + odd);
        
        
        
        // Average of 10 integers
        
        Scanner scs = new Scanner(System.in);
        int sums = 0;

        for(int i = 0; i < 10; i++) {
            sums += scs.nextInt();
        }

        System.out.println("Average: " + (sums / 10.0));
        

	}

}
