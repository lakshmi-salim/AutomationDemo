package basicjava;

public class NestedForLoopPg {

	public static void main(String[] args) {
		// Iterative Statement
		//Nested For Loop
		
		//print the below
				//* * *
				//* * *
				//* * *
				
		for(int i=1;i<=3;i++)
		{
			for(int j=1;j<=3;j++)
			{
				System.out.print(" *");
				
			}
		System.out.println();
		}
		
		//print the below
		//*
		//* * 
		//* * *
		
		for(int i=1;i<=3;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(" *");
				
			}
		System.out.println();
		}
		
		//print the below pattern
		//1
		//2 3
		//4 5 6
		
		int num = 1;
		
		for(int i=1;i<=3;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(num+" "); 
				num++;
			}
		System.out.println();
		}
	}

}
