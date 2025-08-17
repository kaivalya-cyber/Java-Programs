import java.util.Scanner;
import java.lang.Math;
public class Multadd {

    public static double multadd(double a, double b, double c) {
    
    double multadd;
    
    return multadd = a * b + c;
    
}
    public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter value for a: ");
		double a = scanner.nextDouble();
		
		System.out.println("Enter value for b: ");
		double b = scanner.nextDouble();
		
		System.out.println("Enter value for c: ");
		double c = scanner.nextDouble();
		
		double result = multadd(a, b, c);
		
		System.out.println("Your value is: " + result);
	}
}
