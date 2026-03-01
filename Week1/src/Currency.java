import java.util.*;
public class Currency {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the amount: ");
		double a = sc.nextDouble();
		System.out.print("Enter the exchange rate: ");
		double r = sc.nextDouble();
		double C = a * r;
		System.out.println("The converted amount is " + C);
		sc.close();
	}
	

}
