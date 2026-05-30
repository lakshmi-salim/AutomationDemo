package basicjava;

public class ConstructorStudentsPg {
	int stId;
	String stName;
	
	//create Parameterized Constructor
	//syntax: accessModifier ClassName(parameters) 
	public ConstructorStudentsPg(int stId, String stName)
	{
		//using this pointer pointing to the instant variable
		this.stId = stId;
		this.stName = stName;
	}
	
	//create a method to print details
	public void printDetails()
	{
		System.out.println(stId+" "+stName);
	}

	public static void main(String[] args) {
		
		ConstructorStudentsPg obj1 = new ConstructorStudentsPg(101,"Lakshmi");
		obj1.printDetails();

		ConstructorStudentsPg obj2 = new ConstructorStudentsPg(102,"Arya");
		obj2.printDetails();
	}

}
