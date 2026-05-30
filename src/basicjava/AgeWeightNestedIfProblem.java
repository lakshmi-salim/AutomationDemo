package basicjava;

public class AgeWeightNestedIfProblem {

	public static void main(String[] args) {
		//using Nested-if
		
		int age = 18, weight = 44;
		
		if(age>=18)
		{
			if(weight>50)
			{
				System.out.println("Eligible for blood donation");
			}
			else
			{
				System.out.println("Not Eligible: Under weight");
			}
		}
		else
		{
			System.out.println("Not eligible: Minor");
		}

	}

}
