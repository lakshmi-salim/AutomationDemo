package basicjava;

public class Operators {

	public static void main(String[] args) {
		// Operators
		
		int a = 20, b = 30;
		
		// Arithmetic operators
		System.out.println("Value of a+b= "+(a+b));
		System.out.println("Value of a-b= "+(a-b));
		System.out.println("Value of a*b= "+(a*b));
		System.out.println("Value of a/b= "+(a/b));
		System.out.println("Value of a%b= "+(a%b));
		
		// Relational operators
		int v1 = 55, v2 = 73;
		System.out.println("Value of v1>v2 = "+(v1>v2));
		System.out.println("Value of v1<v2 = "+(v1<v2));
		System.out.println("Value of v1>=v2 = "+(v1>=v2));
		System.out.println("Value of v1<=v2 = "+(v1<=v2));
		System.out.println("Value of v1==v2 = "+(v1==v2));
		System.out.println("Value of v1!=v2 = "+(v1!=v2));
		
		// Assignment operators
		//int a = 20, b=30 already declared above. This is also example for Assignment operator
		System.out.println("Value of a+=b : "+ (a+=b)); // a = a+b 20+30=50 a=50
		System.out.println("Value of a-=b : "+ (a-=b)); // a = a-b 50-30=20 a=20
		System.out.println("Value of a*=b : "+ (a*=b)); // a = a*b 20*30=60 a=600
		System.out.println("Value of a/=b : "+ (a/=b)); // a = a/b 60/30=20 a=20

		// Logical operators
		
		String userName = "abc@mail.com";
		String pwd = "Abc@123";
		
		System.out.println((userName=="Abcmail")&&(pwd=="Abc@123")); //AND operator
		System.out.println((userName=="abc@mail.com")||(pwd=="Abc@123")); //OR operator
		System.out.println(!(userName=="Abcmail")); //NOT operator

		//Unary operators: ++ -- 
		
		int v3=4;
		System.out.println(v3++); // first 4 is printed then later v3 is assigned as 5 by adding 1
		System.out.println(++v3);// 6
		System.out.println(v3--);//6  (later 5 is assigned to v3 by -1)
		System.out.println(--v3);//4
		
		//Ternary operators
		//variableName = condition?expression1:expression2
		int c1 = 10, c2 =20;
		String s1 = c1>c2?"c1 is greater":"c2 is greater"; //condition check and print the output statement in one line
		System.out.println(s1);

	}

}
