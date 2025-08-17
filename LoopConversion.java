import java.util.Scanner; // Import the Scanner class

public class LoopConversion {

    public static void main(String[] args) {
        // Original while loop:
        System.out.println("--- Original While Loop Output ---");
        int i_while = 1; // Initialization
        int sum_while = 0;
        while (sum_while < 50) { // Termination condition
            sum_while = sum_while + i_while; // Loop body operations
            i_while++; // Increment
        }
        System.out.println("Final sum from while loop: " + sum_while);
        System.out.println("Final i from while loop: " + i_while);

        // Converted for loop:
        System.out.println("\n--- Converted For Loop Output ---");
        int sum_for = 0;
        int i_for; // Declare i_for here
        for (i_for = 1; i_for < 50; i_for++) { // sum_for is initialized outside, as it's not part of the iteration logic itself
            sum_for = sum_for + i_for; // This line is the core logic inside the loop body
        }
        System.out.println("Final sum from for loop: " + sum_for);
        System.out.println("Final i from for loop: " + i_for);

    }
}
