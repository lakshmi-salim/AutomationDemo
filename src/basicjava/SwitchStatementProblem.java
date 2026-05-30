package basicjava;

public class SwitchStatementProblem {

	public static void main(String[] args) {
		// Decision Statement
		// Display day using switch statement
		
		int day = 4;

		switch(day) {
		    case 1:
		        System.out.println("Monday");
		        break;

		    case 2:
		        System.out.println("Tuesday");
		        break;

		    case 3:
		        System.out.println("Wednesday");
		        break;

		    case 4:
		        System.out.println("Thursday");
		        break;

		    case 5:
		        System.out.println("Friday");
		        break;

		    case 6:
		        System.out.println("Saturday");
		        break;

		    case 7:
		        System.out.println("Sunday");
		        break;

		    default:
		        System.out.println("Invalid day");
		}
		
		
		// basic calculator using Switch
		
		int a = 20, b=10;
		
		char operator = '*';
		
		switch(operator)
		{
		case '+': System.out.println(a+b);
		break;
		case '-': System.out.println(a-b);
		break;
		case '/': System.out.println(a/b);
		break;
		case '*': System.out.println(a*b);
		break;
		default: System.out.println("Invalid operator");
		}

	}

}
