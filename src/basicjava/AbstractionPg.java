package basicjava;
//OOPS Concept:
//3. Abstraction:

abstract class Cars{
	
	abstract public void speedLimit(); //abstract method
	
	public void mileage() {            //regular method
		System.out.println("Cars Mileage");
	}
} 

class BMW extends Cars{

	@Override
	public void speedLimit() {
		System.out.println("BMW Speed Limit");
		
	}
}

class Audi extends Cars{

	@Override
	public void speedLimit() {
		System.out.println("Audi speedlimit");
		
	}
}

public class AbstractionPg {

	public static void main(String[] args) {
		BMW ob1 = new BMW();
		ob1.speedLimit();
		ob1.mileage();
		

	}

}
