package basicjava;

public class ExceptionHandlingPg {

	public static void main(String[] args) {
		
		//using try-catch 
		
		try {
			int a = 40, b = 0;
			int c=a/b;
			System.out.println(c);
		}
		catch(Exception e)
		{
			System.out.println("Error message: "+e.getMessage());
		}
		try {
			String name = null;
			System.out.println(name.length());
			System.out.println(name);
		}
		catch(Exception el)
		{
			System.out.println(el.getMessage());
		}
		System.out.println("Hello");
	}

}
