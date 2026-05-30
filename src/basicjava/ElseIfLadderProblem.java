package basicjava;

public class ElseIfLadderProblem {

	public static void main(String[] args) {
		//else-if ladder problem
		
		int a = 40, b = 25, c = 12;
		
		if(a>b && a>c)
		{
			System.out.println("a is greater");
		}
		else if(b>a && b>c)
		{
			System.out.println("b is greater");
		}
		else
		{
			System.out.println("c is greater");
		}
	}

}
