
public class Triangle {
	public static void main(String[] args) {
		double a = 4.0;
		double b = 9.89;
		double c = 8.0;
		double s = (a+b+c)/2;
		double area = Math.sqrt(s*(s-a)*(s-b)*(s-c));
		
		System.out.println("The area of triangle is "+ area);
		
	}

}
