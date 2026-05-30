package basicjava;

class Testing{
	private int stAge;
	private String stName;
	
	public int getStAge() {
		return stAge;
	}
	public void setStAge(int stAge) {
		this.stAge = stAge;
	}
	public String getStName() {
		return stName;
	}
	public void setStName(String stName) {
		this.stName = stName;
	}
	
	
}

public class EncapsulationPg {

	public static void main(String[] args) {
		
		Testing ob = new Testing();
		ob.setStAge(23);
		System.out.println(ob.getStAge());
		ob.setStName("Lakshmi");
		System.out.println(ob.getStName());

	}

}
