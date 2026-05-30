package basicjava;

class Animals{
	public void animalMethod()
	{
		System.out.println("Animal method");
	}
}

class Lion extends Animal{
	public void lionMethod()
	{
		System.out.println("Lion : Roar");
	}
}

class Tiger extends Animal{
	public void tigerMethod()
	{
		System.out.println("Tiger Method");
	}
}

public class HierarchialInheritence {

	public static void main(String[] args) {
		Lion ob1 = new Lion();
		Tiger ob2 = new Tiger();
		
		ob1.animalMethod();
		ob1.lionMethod();
		
		ob2.animalMethod();
		ob2.tigerMethod();

	}

}
