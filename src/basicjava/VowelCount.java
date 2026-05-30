package basicjava;

import java.util.Scanner;

public class VowelCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a word: ");
		String words = sc.nextLine();
		int vowel = 0;
		words = words.toLowerCase();
		
		char[] c = words.toCharArray();
		for(char temp:c)
		{
			if(temp=='a'|| temp =='e' || temp == 'i' || temp == 'o' || temp == 'u')
			{
				vowel++;
			}
		}

		System.out.println("The vowel count in the word is: "+vowel);
	}

}
