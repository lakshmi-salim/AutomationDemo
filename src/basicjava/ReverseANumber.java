package basicjava;

public class ReverseANumber {

	public static void main(String[] args) {
		//reverse a number
		
				int num = 9876;
				int remd = 0;
				int rev = 0;
				
				while(num>0)
				{
					remd = num%10; //6
					rev = rev * 10 + remd; //6 67 678 6789
					num = num/10;	
				}
				
				System.out.println(rev);

	}

}
