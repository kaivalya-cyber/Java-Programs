import java.util.Scanner;

public class CheckXValue {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input for x
        System.out.print("Enter a number for x: ");
        double x = scanner.nextDouble();

        // Check if x is greater than or equal to 546.7
        if (x >= 546.7) {
            System.out.println("x is greater than or equal to 546.7");
        } else {
            System.out.println("x is less than 546.7");
        }

        scanner.close();
    }
}
//Question 21
