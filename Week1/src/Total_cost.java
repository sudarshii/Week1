import java.util.*;
public class Total_cost {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the quatity of the item: ");
		double q = sc.nextDouble();
		System.out.print("Enter the price of the item: ");
		double p = sc.nextDouble();
		double tc = q * p;
		System.out.println("The total cost of the item is " + tc);
		sc.close();
		}

}
