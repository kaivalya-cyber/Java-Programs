// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This program simulates rolling two dice multiple times,
//              meticulously tracking frequencies using arrays as per requirements,
//              and presenting the results in a clear, formatted output.

import java.util.Random; // Our virtual dice roller!
import java.util.Scanner; // Our listener for your instructions!

public class Dice {

    
    public static int getNRolls(Scanner input) {
        int numberOfRolls; // This will hold your answer.

        // We'll loop forever (or until we get valid input)
        while (true) {
            System.out.print("How many times do you want to roll the dice (1-999)? ");

           
            if (input.hasNextInt()) {
                numberOfRolls = input.nextInt(); 

               
                if (numberOfRolls >= 1 && numberOfRolls <= 999) {
                    return numberOfRolls; 
                } else {
                    
                    System.out.println("Error: Number of rolls must be between 1 and 999.");
                }
            } else {
               
                System.out.println("Error: Invalid input. Please enter a number.");
                input.next(); 
            }
        }
    }

   
    public static int[][] rollDice(int nRolls) {
        // Our 6x6 grid. Java initializes all its numbers to 0, which is perfect for counting!
        int[][] rolls = new int[6][6];
        Random random = new Random(); // Our trusty random number generator, simulating the "roll."

        // We'll roll the dice 'nRolls' number of times.
        for (int i = 0; i < nRolls; i++) {
            // Generating the first die's result: random.nextInt(6) gives us a number from 0 to 5.
            // This is super handy because array indices also go from 0 to 5!
            int die1Result = random.nextInt(6);

            // Same for the second die.
            int die2Result = random.nextInt(6);

           
            rolls[die1Result][die2Result]++;
        }

        return rolls; // Here's our populated grid of combination counts.
    }

   
    public static void printRolls(int[][] rolls) {
        System.out.println("\nFrequencies for individual dice");
        // These are our column headers for Die 2's results.
        System.out.println("      1   2   3   4   5   6");
        // A nice separator line for readability.
        System.out.println("    ------------------------");

        // We go row by row, representing what the first die rolled.
        for (int i = 0; i < rolls.length; i++) {
            // Print the row label (what Die 1 rolled, which is i+1 since i is 0-indexed)
            System.out.printf("%d| ", (i + 1));
            // Then, for each cell in that row (representing Die 2's rolls for that Die 1 value)
            for (int j = 0; j < rolls[i].length; j++) {
     
                System.out.printf("%4d", rolls[i][j]);
            }
            System.out.println(); 
        }
    }

  
    public static int[] calcFrequencies(int[][] rolls) {
        
        int[] totals = new int[11]; 

       
        for (int i = 0; i < rolls.length; i++) {     // 'i' is the 0-indexed result of Die 1
            for (int j = 0; j < rolls[i].length; j++) { // 'j' is the 0-indexed result of Die 2

               
                int currentSum = (i + 1) + (j + 1);

               
                int totalArrayIndex = currentSum - 2;

                // And finally, add the count from the specific combination (e.g., how many 3s and 5s were rolled)
                // to the bucket for its total sum (e.g., how many 8s were rolled).
                totals[totalArrayIndex] += rolls[i][j];
            }
        }

        return totals; 
    }

    public static void printTotals(int[] totals) {
        System.out.println("\nFrequencies of totals");
        // We'll loop through our 'totals' array from its start (index 0) to its end (index 10).
        for (int i = 0; i < totals.length; i++) {
            // The actual sum is (i + 2).
            // Print it: `%2d` for 2 spaces for the sum, `%3d` for 3 spaces for the count.
            System.out.printf(" %2d: %3d\n", (i + 2), totals[i]);
        }
    }

   
    public static void main(String[] args) {
        // Let's get our input listener ready.
        Scanner input = new Scanner(System.in);

       
        int nRolls = getNRolls(input);

        
        int[][] rolls = rollDice(nRolls);

       
        printRolls(rolls);

       
        int[] totals = calcFrequencies(rolls);

       
        printTotals(totals);

     
    }
}
