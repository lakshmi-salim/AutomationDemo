package basicjava;

//Hierarchial Inheritence:

class Member{
	String name;
	int age;
	long phoneno;
	String address;
	int salary;
	
	public void printDetails()
	{
		System.out.println("Name: "+name+", "+"Age: "+age+", "+"Phone No: "+phoneno+", "+"Address: "+address+", "+"Salary: "+salary);
	}
}

class Employee extends Member{
	String memberSpecialization;
}

class Manager extends Member{
	String department;
}

public class EmpManagerPgInheritence {

	public static void main(String[] args) {
		Employee obj1 = new Employee();
		Manager obj2 = new Manager();
		
		obj1.name = "Krishna";
		obj1.age = 28;
		obj1.phoneno = 9989567845l;
		obj1.address = "KKM House";
		obj1.salary = 20000;
		obj1.memberSpecialization ="Software Trainee";
		obj1.printDetails();
		System.out.println("Specialization: "+(obj1.memberSpecialization));
		
		obj2.name = "Lakshmi";
		obj2.age = 25;
		obj2.phoneno = 8989567846l;
		obj2.address = "LLM House";
		obj2.salary = 19000;
		obj2.department = "IT";
		obj2.printDetails();
		System.out.println("Department: "+(obj2.department));
	}

}
