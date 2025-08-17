// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This program uses arrays and arthematic operation to deduce if a number a user inputs is divisible the the factors a user inputs



import java.util.Scanner; 

public class ArrayOperations {
	
    public static boolean areFactors(int n, int[] f) {
        // If the array of factors is empty, by definition, all (zero) elements are factors.
        if (f == null || f.length == 0) {
            return true;
        }

        // Iterate through each element in the array f
        for (int i = 0; i < f.length; i++) {
           
            if (f[i] == 0 || n % f[i] != 0) {
                return false; 
            }
        }
        return true; // If the loop completes, all elements are factors
    }

    // Main method for testing with user input
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a Scanner object

        System.out.println("--- Testing areFactors with User Input ---");

        System.out.print("Enter the integer 'n' to check factors against: ");
        int n = scanner.nextInt(); // Read 'n' from the user

        System.out.print("Enter the number of elements for the factors array: ");
        int factorsSize = scanner.nextInt(); // Read the size of the factors array

        if (factorsSize < 0) {
            System.out.println("Array size cannot be negative. Exiting.");
            scanner.close(); // Close the scanner before exiting
            return;
        }

        int[] userFactorsArray = new int[factorsSize]; // Declare the factors array

        if (factorsSize > 0) {
            System.out.println("Enter " + factorsSize + " integer elements for the factors array:");
            for (int i = 0; i < factorsSize; i++) {
                System.out.print("Factor " + (i + 1) + ": ");
                userFactorsArray[i] = scanner.nextInt(); // Read each factor from the user
            }
        }

        // Call the areFactors method with user-provided inputs
        boolean result = areFactors(n, userFactorsArray);

        if (result) {
            System.out.println("Every value in the array is a factor of " + n + ".");
        } else {
            System.out.println("Not all values in the array are factors of " + n + ".");
        }
    }
}
