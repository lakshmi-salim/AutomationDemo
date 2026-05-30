package basicjava;

class BasicAnimal{
	public void eat()
	{
		System.out.println("eat method");
	}
	public void sleep()
	{
		System.out.println("sleep method");
	}
}

class Monkey extends BasicAnimal{
	public void jump()
	{
		System.out.println("Jump!");
	}
	public void bite()
	{
		System.out.println("Bite!");
	}
}

class Human extends Monkey{
	public void speak()
	{
		System.out.println("Speak method");
	}
}

public class InheritencePg {

	public static void main(String[] args) {
		Human ob1 = new Human();
		Monkey ob2 = new Monkey();
		
		ob1.bite();
		ob1.eat();
		ob1.jump();
		ob1.sleep();
		ob1.speak();
		
		ob2.bite();
		ob2.eat();
		ob2.jump();
		ob2.sleep();

	}

}
