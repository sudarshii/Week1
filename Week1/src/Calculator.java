import java.util.*;
public class Calculator {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the first number: ");
		double a = sc.nextDouble();
		System.out.print("Enter the second number: ");
		double b = sc.nextDouble();
		System.out.print("Enter the operator: \n1 = '+' \n2 = '-' \n3 = '*' \n4 = '/");
		int operator = sc.nextInt();
		
		double add = a + b;
		double sub = a - b;
		double mul = a * b;
		double div = a / b;
		
		switch (operator) {
		case 1 : System.out.println(add);
		break;
		case 2 : System.out.println(sub);
		break;
		case 3 : System.out.println(mul);
		break;
		case 4 : if (b == 0) {
			System.out.println("Invalid Division.");
		} else {
			System.out.println(div);
		}
		break;
		default : System.out.println("Invalid operator!");
		}
		sc.close();
	}

}
