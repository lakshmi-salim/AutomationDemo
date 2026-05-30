package basicjava;

interface Bike{
	public void acceleration();
	public void speed();
}

interface Vehicles{
	public void mileage();
}

class Splendor implements Bike,Vehicles{

	@Override
	public void mileage() {
		System.out.println("Mileage of vehicle");
		
	}

	@Override
	public void acceleration() {
		System.out.println("Acceleration of Bike");
		
	}

	@Override
	public void speed() {
		System.out.println("Speed of Bike");
		
	}
	
}

public class InterfacePg {

	public static void main(String[] args) {
		Splendor ob = new Splendor();
		ob.acceleration();
		ob.mileage();
		ob.speed();

	}

}
