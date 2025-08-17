// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This program uses defined methods to imitate a calculator

public class Calc {


    private static void printUsage() {
        System.out.println("Usage: number plus|minus|times|div number");
    }

    public static void main(String[] args) {
        // Check if the correct number of arguments is provided (3 arguments expected)
        if (args.length != 3) {
            printUsage();
            return; // Exit the program
        }

        double num1;
        double num2;
        String operation = args[1]; // The operation string (e.g., "plus", "minus")

        try {
            // Parse the first number from the command-line arguments
            num1 = Double.parseDouble(args[0]);
            // Parse the second number from the command-line arguments
            num2 = Double.parseDouble(args[2]);
        } catch (NumberFormatException e) {
            // If parsing fails, it means one of the numbers is not a valid double
            System.out.println("Error: Invalid number format. Please ensure numbers are valid.");
            printUsage();
            return; // Exit the program
        }

        double result;
        // Use equalsIgnoreCase to handle "plus", "PLUS", "Plus", etc.
        switch (operation.toLowerCase()) { // Convert operation to lowercase for consistent comparison
            case "plus":
                result = num1 + num2;
                System.out.println(result);
                break;
            case "minus":
                result = num1 - num2;
                System.out.println(result);
                break;
            case "times":
                result = num1 * num2;
                System.out.println(result);
                break;
            case "div":
                // Handle division by zero to prevent runtime errors
                if (num2 == 0) {
                    System.out.println("Error: Division by zero is not allowed.");
                    return; // Exit the program
                }
                result = num1 / num2;
                System.out.println(result);
                break;
            default:
                // If the operation string does not match any known operation
                System.out.println("Unknown operation " + operation);
                break;
        }
    }
}
