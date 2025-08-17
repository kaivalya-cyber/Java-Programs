import java.util.Scanner;

public class CheckEvenNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input for x
        System.out.print("Enter an integer for x: ");
        int x = scanner.nextInt();

        // Input for y
        System.out.print("Enter an integer for y: ");
        int y = scanner.nextInt();

        // Check if both x and y are even
        if (x % 2 == 0 && y % 2 == 0) {
            System.out.println("Both x and y are even numbers.");
        } else {
            System.out.println("Either x or y is not even.");
        }

        scanner.close();
    }
}
//Question 12
