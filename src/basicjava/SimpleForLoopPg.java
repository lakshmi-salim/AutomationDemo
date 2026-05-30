package basicjava;

public class SimpleForLoopPg {

	public static void main(String[] args) {
		// Control Structures- 2. Iterative Statements
		
		// Simple For Loop
		int i;
		for(i=1;i<=10;i++)
		{
			System.out.println(i);
		}

		
		String name = "Lakshmi";
		for(i=1;i<=10;i++)
		{
			System.out.println(name);
		}
		
		String institute = "Luminar";
		for(i=1;i<=10;i++)
		{
			System.out.println(institute);
		}
		
		//print a to z using for loop
		
		for(char ch = 'A'; ch<='Z'; ch++)
		{
			System.out.println(ch);
		}
		
		//print multiple of 5
		
		int f;
		for(f=1;f<=50;f++)
		{
			if(f%5==0)
			{
				System.out.println(f);
			}
			
		}
		
		int num = 5;
		for(int j = 1; j<=10;j++)
		{
			System.out.print(j+"*5 = "+num*j);
		}
	}

}
