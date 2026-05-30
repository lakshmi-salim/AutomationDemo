package basicjava;

//OOPS Concept:
//Polymorphism:
//1. Method Overloading: Same method name with different signatures
//Signatures means no. of or type of or order of args or parameters.

public class MethodOverloadingPg {
	
	public void add()
	{
		int a = 30, b = 50;
		int c = a+b;
		System.out.println(c);
	}
	
	public void add(int a, int b)
	{
		int c= a+b;
		System.out.println(c);
	}

	public void add(double a, double b)
	{
		double c=a+b;
		System.out.println(c);
	}
	
	public void add(int a, int b, int c)
	{
		int d = a+b+c;
		System.out.println(d);
	}
	
	public static void main(String[] args) {
		
		MethodOverloadingPg ob = new MethodOverloadingPg();
		ob.add();
		ob.add(20.5, 70);
		ob.add(40, 7);
		ob.add(2, 5, 7);

	}

}
