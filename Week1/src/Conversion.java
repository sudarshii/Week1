import java.util.*;
public class Conversion {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the distance in miles: ");
		double m = sc.nextDouble();
		double k = m * 1.60934;
		System.out.println("The distance in kilometers is " + k);
		sc.close();
	}

}
