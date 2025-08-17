// App.java
import java.util.Scanner; // Required for reading user input
import java.util.Random;  // Required for generating random numbers

public class App {

    // --- Task 1: Define constant, use Scanner, calculate, round, and printf output ---
    // Define a constant value. Constants are typically declared as final static.
    public static final double PI_VALUE = 3.1415926535;

    
    public static void performBasicOperations() {
        System.out.println("\n--- Task 1: Basic Operations ---");

        Scanner scanner = new Scanner(System.in); // Create a Scanner object for input

        System.out.println("The value of PI is: " + PI_VALUE); // Using the defined constant

        System.out.print("Enter first number (integer): ");
        int num1 = scanner.nextInt(); // Read integer input

        System.out.print("Enter second number (integer): ");
        int num2 = scanner.nextInt(); // Read integer input

        System.out.print("Enter third number (integer): ");
        int num3 = scanner.nextInt(); // Read integer input

        // Calculate the average, which will be a double
        double average = (double) (num1 + num2 + num3) / 3;

        // Rounding using the "staircase technique" (adding 0.5 and casting to int for nearest integer)
        // This technique works for positive numbers. For general rounding, Math.round() is preferred.
        int roundedAverage = (int) (average + 0.5);

        // Print output using printf for formatted output
        System.out.printf("You entered: %d, %d, and %d%n", num1, num2, num3);
        System.out.printf("The calculated average is: %.2f%n", average); // Format to 2 decimal places
        System.out.printf("The average rounded (staircase technique) is: %d%n", roundedAverage);
    }


    // --- Task 2: Overloaded evaluate methods ---

    
    public static int evaluate(int a, int b, int c) {
        System.out.println("Evaluate method (3 ints) called.");
        return a + b + c;
    }

    
    public static double evaluate(double d1, double d2, int i) {
        System.out.println("Evaluate method (2 doubles + 1 int) called.");
        return d1 * d2 * i;
    }


    // --- Task 3: Generate random credit score, store, check range with if, use println only ---

    
    public static void generateAndCheckCreditScore() {
        System.out.println("\n--- Task 3: Credit Score Generator ---");

        Random random = new Random(); // Create a Random object
        // Generate a random integer between 500 (inclusive) and 801 (exclusive)
        // This gives a range from 500 to 800.
        int creditScore = random.nextInt(301) + 500; // 301 is (800 - 500 + 1)

        System.out.println("Generated Credit Score: " + creditScore); // Store and print

        // Check if the score is within the expected range using an if statement
        if (creditScore >= 500 && creditScore <= 800) {
            System.out.println("The credit score is within the valid range (500-800).");
        } else {
            System.out.println("Error: The credit score is outside the valid range.");
        }
    }


    // --- Task 4: String manipulation using for loop, .length(), character operations ---

    
    public static String modifyString(String originalString) {
        System.out.println("\n--- Task 4: String Manipulation ---");
        StringBuilder modifiedString = new StringBuilder(); // Use StringBuilder for efficient string modification

        System.out.println("Original String: " + originalString);

        // Iterate through the string in reverse using a for loop
        for (int i = originalString.length() - 1; i >= 0; i--) {
            char currentChar = originalString.charAt(i); // Get character at index i

            // Capitalize every second character (from the end's perspective)
            if ((originalString.length() - 1 - i) % 2 == 0) { // Check if it's an even position from the end (0-indexed)
                modifiedString.append(Character.toUpperCase(currentChar));
            } else {
                modifiedString.append(currentChar);
            }
        }
        return modifiedString.toString(); // Convert StringBuilder to String
    }


    // --- Task 5: Count pattern occurrences in a string using only String methods (no regex) ---

    public static int countPatternOccurrences(String text, String pattern) {
        System.out.println("\n--- Task 5: Pattern Count in String ---");
        System.out.println("Text: \"" + text + "\"");
        System.out.println("Pattern: \"" + pattern + "\"");

        int count = 0;
        int lastIndex = 0; // Starting search index

        // Loop until indexOf returns -1 (pattern not found)
        while (lastIndex != -1) {
            // Find the next occurrence of the pattern starting from lastIndex
            lastIndex = text.indexOf(pattern, lastIndex);

            // If the pattern is found, increment count and update lastIndex
            if (lastIndex != -1) {
                count++;
                lastIndex += pattern.length(); // Move the search start past the found pattern
            }
        }
        return count;
    }


    public static void main(String[] args) {
        // Call Task 1 demonstration
        performBasicOperations();

        // Call Task 2 demonstrations (Overloaded Methods)
        System.out.println("\n--- Task 2: Overloaded Methods ---");
        int sumOfInts = evaluate(10, 20, 30);
        System.out.println("Result of evaluate(10, 20, 30): " + sumOfInts);

        double productOfDoublesAndInt = evaluate(2.5, 4.0, 5);
        System.out.println("Result of evaluate(2.5, 4.0, 5): " + productOfDoublesAndInt);

        // Call Task 3 demonstration
        generateAndCheckCreditScore();

        // Call Task 4 demonstration (String Manipulation)
        String originalStr = "Hello World Java";
        String modifiedStr = modifyString(originalStr);
        System.out.println("Modified String: " + modifiedStr);

        // Call Task 5 demonstration (Pattern Count)
        String textToSearch = "banana nanana pineapple banana";
        String patternToFind = "nana";
        int occurrences = countPatternOccurrences(textToSearch, patternToFind);
        System.out.println("Occurrences of \"" + patternToFind + "\": " + occurrences);

        String text2 = "ababab";
        String pattern2 = "aba";
        int occurrences2 = countPatternOccurrences(text2, pattern2);
        System.out.println("Occurrences of \"" + pattern2 + "\": " + occurrences2); // Should be 2

        
    }
}
