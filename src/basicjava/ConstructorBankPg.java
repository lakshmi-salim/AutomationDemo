package basicjava;

public class ConstructorBankPg {
	long accNum;
	String accHolder;
	int accBalance;
	
	public ConstructorBankPg(long accNum, String accHolder, int accBalance)
	{
		this.accNum = accNum;
		this.accHolder = accHolder;
		this.accBalance = accBalance;
	}

	public void bankDetails()
	{
		System.out.println("accNum: "+accNum+", "+"Holder Name: "+accHolder+", "+"accBalance: "+accBalance);
	}
	
	public static void main(String[] args) {
		
		ConstructorBankPg hd1 = new ConstructorBankPg(1234567,"Lakshmi",19000);
		hd1.bankDetails();
		
		ConstructorBankPg hd2 = new ConstructorBankPg(7654321,"Arjun",16000);
		hd2.bankDetails();
		
		ConstructorBankPg hd3 = new ConstructorBankPg(9876543,"Anandu",20000);
		hd3.bankDetails();
	}

}
