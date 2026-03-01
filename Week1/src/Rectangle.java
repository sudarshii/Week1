import java.util.*;
public class Rectangle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the length of the reactangle:");
		double l = sc.nextDouble();
		System.out.print("Enter the breadth of the ractangle: ");
		double b = sc.nextDouble();
		double perimeter = 2 * (l + b);
		
		System.out.println("The perimeter of a rectangle is "+ perimeter);
		sc.close();
		}
	}


