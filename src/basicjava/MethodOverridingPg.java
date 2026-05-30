package basicjava;
//Polymorphism:
//2. Method Overriding:
//It uses same method name and same signatures 
class Parent1{
	public void job()
	{
		System.out.println("Engineer");
	}
}

class Son extends Parent1{

	@Override                  // Right click under the Son class--> Source-->click Overriding--> Select the checkbox of the method to be override
	public void job() {
		System.out.println("Doctor");
		super.job(); // this super is given to get the content of the method "job" in the immediate parent class of Son (child) class
	}
}

public class MethodOverridingPg {

	public static void main(String[] args) {
	
		Son ob = new Son();
		ob.job();

	}

}
