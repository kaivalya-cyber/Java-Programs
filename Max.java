// 2. Max Program with Command Line Arguments

public class Max {
    public static void main(String[] args) {
        
        // 'args' is an array of String objects that holds the command-line arguments.
        // Each element in the 'args' array corresponds to a separate argument provided when running the program.

        // Check if any arguments were provided.
        // If args.length is 0, it means no numbers were passed.
       
        if (args.length == 0) {
            System.out.println("Please provide at least one number as a command-line argument.");
            return; 
        }

        // Initialize 'max' with the first argument.
        // Integer.parseInt() converts a String argument into an int primitive type.
       
        int max = Integer.parseInt(args[0]);

        // Iterate through the rest of the arguments, starting from the second one (index 1).
        
        for (int i = 1; i < args.length; i++) {
            
            // Convert the current argument String to an int.
            
            int currentNum = Integer.parseInt(args[i]);

            // Compare the current number with the current maximum.
            // If the current number is greater, update 'max'.
            
            if (currentNum > max) {
                max = currentNum;
            }
        }

        // Print the final maximum value found.
        System.out.println("The maximum value is: " + max);
    }
}

/*
 * To pass command line arguments in Geany:
 * 1. Save this code as Max.java.
 * 2. Go to Build -> Set Build Commands.
 * 3. Locate the 'Execute commands' field (usually something like 'java "%e"').
 * 4. Modify it to: java "%e" 10 3 -55 0 -14
 * 5. Click OK.
 * 6. Compile (F8) and Execute (F5) the program.
 * Expected Output: The maximum value is: 10
 */
