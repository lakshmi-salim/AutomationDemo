package oopspkg;

public class AccessModifierPg {

	private String methodName;
	protected int pin;
	int marks; // default
	public int phNumber;
	
	
	public static void main(String[] args) {
		
		AccessModifierPg ob = new AccessModifierPg();
		ob.marks = 90;
		ob.methodName = "Private";
		ob.pin = 0011;
		ob.phNumber = 95345345;

	}

}
