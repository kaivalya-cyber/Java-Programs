// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This program uses array operations to iterate loop containing methods to achieve specific results


import java.util.Arrays;


public class ArrayOperation {

  
    public static void main(String[] args) {

        // --- Task 1: Array Basics ---
        System.out.println("--- Task 1: Array Basics ---");

        String[] prog_lang = {"Python", "Java", "C++"};
        System.out.println("Initial array 'prog_lang': " + Arrays.toString(prog_lang));

        // Check the size of the array using the 'length' property.
        System.out.println("Size of 'prog_lang' array: " + prog_lang.length); // Output: 3


        // Attempting to 'add' a fourth string 'Javascript':
        // Note: A fixed-size array like 'String[] prog_lang = new String[3];'
        // cannot directly add a fourth element by assigning to index 3 (prog_lang[3] = \"Javascript\").
        // This would result in an 'ArrayIndexOutOfBoundsException' at runtime.");
        // To truly add, you'd typically create a new, larger array or use ArrayList.

       

        // --- Task 2: Check Number in Array Method ---
        System.out.println("\n--- Task 2: Check Number in Array ---");

        int[] numbers = {10, 20, 30, 40, 50, 60, 70};
        System.out.println("Array of numbers: " + Arrays.toString(numbers));

        // Test cases for checkNumberInArray method
        checkNumberInArray(numbers, 40); 
        checkNumberInArray(numbers, 99); 
        checkNumberInArray(numbers, 10); 


       // Task 3: Character Array and Enhanced for Loop -- Modified
	System.out.println("--- Task 3: Character Array and Enhanced for Loop ---"); 

	// Declare an array of characters called letters and initialize it
	// with the first 10 letters of the alphabet.
	char[] letters = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j'};
	System.out.println("Array of characters 'letters': " + java.util.Arrays.toString(letters));

	System.out.println("\nIterating through 'letters' for the first 6 elements (a-f):");

	// Loop for i < 6, where 6 corresponds to the 6th letter ('f')
	for (int i = 0; i < 6; i++) {
    // Assign the current letter to a char variable
    char currentLetter = letters[i];
    // The index 'i' is already an int variable

    // Print each letter on a new line
    System.out.println(currentLetter);
}

}

   
    public static void checkNumberInArray(int[] arr, int num) {
        boolean found = false; 
        int foundIndex = -1;   

        
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == num) { 
                found = true;   
                foundIndex = i; 
                break;          
            }
        }

        // Print the result based on whether the number was found.
        if (found) {
            System.out.println("The number " + num + " is found at index " + foundIndex);
        } else {
            System.out.println("The number " + num + " is not found in the array.");
        }
    }
}
