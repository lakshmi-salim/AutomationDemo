package basicjava;

class Animal{
	public void animalMethod()
	{
		System.out.println("Animal Method");
	}
}

class Dog extends Animal{
	
	public void dogMethod()
	{
		System.out.println("Dog : Bark");
	}
}

class Pup extends Dog{
	
	public void pupMethod()
	{
		System.out.println("Pup : Breed");
	}
}

public class MultiLevelInheritence {

	public static void main(String[] args) {
		Pup ob = new Pup();
		ob.animalMethod();
		ob.dogMethod();
		ob.pupMethod();

	}

}
