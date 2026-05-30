package basicjava;

import java.util.Scanner;

public class ReverseStringPg {

	public static void main(String[] args) {
		// 1st method

		Scanner sc = new Scanner(System.in);
        System.out.println("Enter a word: ");

//        String word = sc.nextLine();
//        char[] ch = word.toCharArray();
//
//        // reverse char array
//        char[] rev = new char[ch.length];
//
//        for (int i = 0; i < ch.length; i++) {
//            rev[i] = ch[ch.length - 1 - i];
//        }
//
//        String reversed = new String(rev);
//
//        if (word.equals(reversed)) {
//            System.out.println("Palindrome");
//        } else {
//            System.out.println("Not Palindrome");
//        }
		
		//2nd method
		
		
        String str = sc.nextLine();
        String reversed = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reversed = reversed + str.charAt(i);
        }

        System.out.println(reversed);
        
        if(str.equals(reversed))
        {
        	System.out.println("The string is Palindrome");
        }
        else
        {
        	System.out.println("The string is not Palindrome");
        }
		    
		
		
	}

}
