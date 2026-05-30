package basicjava;

import java.util.Scanner;

abstract class Banks{
	
	abstract public void accDetails();
	abstract public void balance();
	abstract public void withdraw();
	abstract public void deposit();
} 

class HDFC extends Banks{
	int accNum;
	String holderName;
	int balance = 10000;
	int withdrw;
	int deposit; 
	
	Scanner sc = new Scanner(System.in);
	@Override
	public void accDetails() {
		System.out.println("Enter acc Num: ");
		accNum = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Holder Name: ");
		holderName = sc.nextLine();
		System.out.println("acc details: accNum: "+accNum+", "+"holderName: "+holderName+", "+"current balance: "+balance);
		
	}

	@Override
	public void balance() {
		
		System.out.println("final balance amount: "+balance);
		
	}

	@Override
	public void deposit() {
		
		System.out.println("Enter deposit amount");
		deposit = sc.nextInt();
		
		balance = balance + deposit;
		
		System.out.println("The current balance after deposit: "+balance);
		
	}

	@Override
	public void withdraw() {
		System.out.println("Enter withdraw amount");
		withdrw = sc.nextInt();
		
		balance = balance - withdrw;
		
		System.out.println("The current balance after withdraw: "+balance);

		
	}
	
}



public class BankPgAbstraction {

	public static void main(String[] args) {
		
		HDFC ob = new HDFC();
		ob.accDetails();
		ob.balance();
		ob.deposit();
		ob.withdraw();

	}

}
