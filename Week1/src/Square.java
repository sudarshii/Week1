import java.util.*;
public class Square {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a side of a square:");
		double a = sc.nextDouble();
		double area = Math.pow(a, 2);
		System.out.println("The area of the square is " + area);
		sc.close();
	}

}
