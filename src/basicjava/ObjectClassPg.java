package basicjava;

public class ObjectClassPg {
	int empId;
	String empName;
	String empDesignation;
	
	public void printDetails()
	{
		System.out.println(empId);
		System.out.println(empName);
		System.out.println(empDesignation);
	}
	
	public void concatDetails()
	{
		System.out.println(empName+" "+empDesignation);
	}
	

	public static void main(String[] args) {
		ObjectClassPg emp1 = new ObjectClassPg(); //constructor is ObjectClassPg()
		ObjectClassPg emp2 = new ObjectClassPg();
		ObjectClassPg emp3 = new ObjectClassPg();
		
		emp1.empId = 111;
		emp1.empDesignation = "Software Engineer";
		emp1.empName = "Lakshmi";
		emp1.printDetails();
		emp1.concatDetails();
		
		emp2.empId = 112;
		emp2.empDesignation = "Software Tester";
		emp2.empName = "Arjun";
		emp2.printDetails();
		
		emp3.empId = 113;
		emp3.empDesignation = "Software Developer";
		emp3.empName = "Anandu";
		emp3.printDetails();
	}

}
