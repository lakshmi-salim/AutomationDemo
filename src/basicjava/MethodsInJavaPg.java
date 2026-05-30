package basicjava;

public class MethodsInJavaPg {

	//method without return type and without parameters
	public void add()
	{
		int a = 50, b = 20;
		int c = a+b;
		System.out.println(c);
	}
	
	//method without return type and with parameters
	public void sub(int a, int b)
	{
		int c = a-b;
		System.out.println(c);
	}
	
	//method with return type and without parameters
	public int mul()
	{
		int a=10,b=90;
		int c = a*b;
		return c; //return is a jumping statement used for return type methods
	}
	
	//method with return type and with parameters
	public double div(double a, double b)
	{
		double c = a/b;
		return c;
	}
	
	
	public static void main(String[] args) {
		MethodsInJavaPg ob = new MethodsInJavaPg();
		ob.add();
		ob.sub(50, 20);
		int mulAns = ob.mul();
		System.out.println(mulAns);
		System.out.println(ob.div(200, 300));

	}
}
