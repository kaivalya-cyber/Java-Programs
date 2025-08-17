// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This program uses an enhanced for loop to iterate to check if a word follows alphabetical order

import java.util.Scanner; 
public class AbecedarianChecker {

    public static boolean isAbecedarian(String s) {
        
        String lowerCaseS = s.toLowerCase();

        // Edge case: If the word has 0 or 1 letter, it is always considered abecedarian.
     
        if (lowerCaseS.length() <= 1) {
            return true;
        }

        // Iterate through the string, comparing each character with the one immediately following it.
        
        for (int i = 0; i < lowerCaseS.length() - 1; i++) {
            char currentChar = lowerCaseS.charAt(i);     
            char nextChar = lowerCaseS.charAt(i + 1);     

            
            if (currentChar > nextChar) {
                return false; // Found a character out of order, so return false immediately.
            }
        }

        
        return true;
    }
    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter words.
        System.out.println("Enter words separated by spaces (e.g., Almost BeGIn Boo AGNosy Chirps Professor Java coffee):");
        String inputLine = scanner.nextLine(); 

       
        String[] inputArray = inputLine.split(" ");

        System.out.println("\nThe abecedarian words are found at:");

        // Iterate through the array of words provided by the user.
        for (int i = 0; i < inputArray.length; i++) {
            String word = inputArray[i]; // Get the current word from the array.

            // Call the isAbecedarian method to check if the current word is abecedarian.
            if (isAbecedarian(word)) {
               
                System.out.println("Index " + i + ": \"" + word + "\"");
            }
        }
    }
}
