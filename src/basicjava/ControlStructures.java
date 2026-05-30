package basicjava;

public class ControlStructures {

	public static void main(String[] args) {
		//Decision statements
		// if and if-else statements
		
		int a = 10;
		
		if(a<10)
		{
			System.out.println("a is a negative number");
		}

		else
		{
			System.out.println("a is a positive number");
		}
		
		//else-if statements
		
		int i = 39;
		
		if(i<0)
		{
			System.out.println("i is a negative number");
		}
		
		else if(i>0)
		{
			System.out.println("i is a positive number");
		}
		
		else
		{
			System.out.println("i is zero");
		}
		
		//Nested-if statement
		//syntax:
		//if(condition1)
		// {
		//  if(condition2)
		//  {
			// statements....
		//  }
		//  else
		//  {
		//  ....... 
		//  }
		// }
		//else
		//{
		//.......
		//}
	}

}
