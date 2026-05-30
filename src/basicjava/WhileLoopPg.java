package basicjava;

public class WhileLoopPg {

	public static void main(String[] args) {
		// Iterative Statement- While Loop
		
		//print 1 to 10
		
		int i= 1;
		while(i<=10)
		{
			System.out.println(i);
			i++;
		}

		//print count of digits
		
		int cn = 123456;
		int count = 0;
		while(cn>0)
		{
			cn = cn/10;
			count++;
		}
		System.out.println("The count of digits = "+ count);
		
		
		
		
		//find Armstrong number or not
		
		int am = 153;
		int temp = am;
		int arm = temp;
		int sum = 0;
		int rem = 0;
		int counts = 0;
		
		
		while(am>0)
		{
			am = am/10;
			counts++;
		}
	
		while(temp>0)
		{
			rem = temp%10;
			
			sum += Math.pow(rem,counts); 
			
			temp = temp/10;
		}
		
		if(sum == arm)
		{
			System.out.println("The number is Armstrong");
		}
		else
		{
			System.out.println("The no. is not Armstrong");
		}
		
		
		
		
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
