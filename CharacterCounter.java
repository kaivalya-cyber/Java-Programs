// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This program reads a paragraph and counts the frequency of each character using ArrayLists.
import java.util.ArrayList;
import java.util.Scanner;

public class CharacterCounter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter a paragraph:");
        String paragraph = scanner.nextLine();

        // Convert the paragraph to lowercase
        paragraph = paragraph.toLowerCase();

        ArrayList<Character> uniqueCharacters = new ArrayList<>();
        ArrayList<Integer> characterCounts = new ArrayList<>();

        for (int i = 0; i < paragraph.length(); i++) {
            char currentChar = paragraph.charAt(i);

            // Check if the character is already in our uniqueCharacters list
            if (uniqueCharacters.contains(currentChar)) {
                // If it is, get its index
                int index = uniqueCharacters.indexOf(currentChar);
                // Increment its count in the characterCounts list
                characterCounts.set(index, characterCounts.get(index) + 1);
            } else {
                // If it's a new character, add it to uniqueCharacters
                uniqueCharacters.add(currentChar);
                // And initialize its count to 1 in characterCounts
                characterCounts.add(1);
            }
        }

        System.out.println(uniqueCharacters);
        System.out.println(characterCounts);

        scanner.close();
    }
}
