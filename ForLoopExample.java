import java.util.Scanner; 


public class ForLoopExample {

    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);

        int userNumber;

        // Loop until a positive number is entered
        do {
            System.out.print("Please enter a positive number: ");
            // Check if the next input is an integer
            if (scanner.hasNextInt()) {
                userNumber = scanner.nextInt(); // Read the integer input
                // Check if the number is positive
                if (userNumber > 0) {
                    break; // Exit the loop if a positive number is entered
                } else {
                    System.out.println("Invalid input. Please enter a positive number.");
                }
            } else {
                // Consume the invalid input to prevent an infinite loop
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.next();
            }
        } while (true); // Loop indefinitely until a valid positive number is provided

        System.out.println("Numbers from 0 to " + userNumber + ":");
         
        for (int i = 0; i <= userNumber; i++) {
            System.out.println(i); 
        }
    }
}
