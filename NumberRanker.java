import java.util.Scanner; 

public class NumberRanker {

    public static void numberRank(int num1, int num2, int num3) {
       
        // Case 1: num1 is the smallest or equal to the smallest
        if (num1 <= num2 && num1 <= num3) {
            System.out.print("Numbers in increasing order: " + num1 + ", ");
            // Now determine the order of num2 and num3
            if (num2 <= num3) {
                System.out.println(num2 + ", " + num3);
            } else {
                System.out.println(num3 + ", " + num2);
            }
        }
        // Case 2: num2 is the smallest or equal to the smallest
        else if (num2 <= num1 && num2 <= num3) {
            System.out.print("Numbers in increasing order: " + num2 + ", ");
            // Now determine the order of num1 and num3
            if (num1 <= num3) {
                System.out.println(num1 + ", " + num3);
            } else {
                System.out.println(num3 + ", " + num1);
            }
        }
        // Case 3: num3 is the smallest (it's the only remaining possibility)
        else {
            System.out.print("Numbers in increasing order: " + num3 + ", ");
            // Now determine the order of num1 and num2
            if (num1 <= num2) {
                System.out.println(num1 + ", " + num2);
            } else {
                System.out.println(num2 + ", " + num1);
            }
        }
    }

    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Number Ranker with User Input ---");

        // Prompt the user for the first number
        System.out.print("Enter the first number: ");
        int num1 = scanner.nextInt();

        // Prompt the user for the second number
        System.out.print("Enter the second number: ");
        int num2 = scanner.nextInt();

        // Prompt the user for the third number
        System.out.print("Enter the third number: ");
        int num3 = scanner.nextInt();

        // Call the numberRank method with the user-provided inputs
        numberRank(num1, num2, num3);
        
        System.out.println("\nThank you for using the Number Ranker!");
    }
}
