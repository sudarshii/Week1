import java.util.*;
public class maths {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the first number: ");
		double a = sc.nextDouble();
		System.out.print("Enter the second number: ");
		double b = sc.nextDouble();
		
		double add = a + b;
		System.out.println("The sum of the numbers is " + add + ".");
		double sub = a - b;	
		System.out.println("The difference of the numbers is " + sub + ".");
		double pro = a * b;
		System.out.println("The product of the numbers is " + pro + ".");
		double quo = a / b;
		 if (b == 0) {
			System.out.println("Invalid Division.");
		} else {
			System.out.println("The quotient of the numbers is " + quo + ".");
			sc.close();
		}
		
	}

}
