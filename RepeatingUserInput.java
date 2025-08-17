// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This program uses the echo class to repeat what a user has said 
import java.util.Scanner;

public class RepeatingUserInput {
    public static void main(String[] args) {
        String line;
        Scanner in = new Scanner(System.in);
        // Create a new Scanner object to read input from the standard input (keyboard)
		//The Scanner class receives user input and parses them into int, double, default String, etc.
        System.out.print("Type something: ");
        // Prompt the user to type something
        line = in.nextLine();
        System.out.println("You said: " + line);
		// Print back what the user typed, prepended with "You said: "
        System.out.print("Type something else: ");
        line = in.nextLine();
        System.out.println("You also said: " + line);
        // Print back the second input
    }
}

