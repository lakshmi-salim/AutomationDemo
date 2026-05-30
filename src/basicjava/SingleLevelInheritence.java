package basicjava;
//OOPS Concept:
//1.Inheritence:
//a. Single Level Inheritence:

class Parent{
	int age;
	String name;
	
	public void parentMethod()
	{
		System.out.println("Job");
	}
}

class Child extends Parent{
	int quali;
	
	public void childMethod()
	{
		System.out.println("Degree");
	}
}

public class SingleLevelInheritence {

	public static void main(String[] args) {
		
		Child ob = new Child();
		ob.childMethod();
		ob.parentMethod();

	}

}
