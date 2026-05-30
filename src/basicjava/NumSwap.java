package basicjava;

public class NumSwap {

	public static void main(String[] args) {
		int a = 10, b=20;
		int c;
		c = a;
		a = b;
		b = c;
		
		System.out.println("The value of a,b = "+ (a)+","+(b));

		
		//or in other ways without temp variable
		int d = 10, e = 20;
		d = d+e;//10+20=30
		e = d-e;//30-20=10
		d = d-e;//30-10=20
		System.out.println("Value of d after swapping: "+d);
		System.out.println("Value of e after swapping: "+e);

				
	}

}

