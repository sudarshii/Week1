import java.util.*;
public class Fahrenheit {
	public static void main (String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the temperature in celsius: ");
		double C = sc.nextDouble();
		double F =  (C * (9/5) + 32);
		System.out.println("The temperature in Fahrenheit is " + F);
		sc.close();
	}

}
