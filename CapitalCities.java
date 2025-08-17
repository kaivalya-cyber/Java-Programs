// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This program uses an array list to store string values.

import java.util.ArrayList;

public class CapitalCities {
    public static void main(String[] args) {
        // Create an ArrayList for storing String values. Call it capitalCity
        ArrayList<String> capitalCity = new ArrayList<>();

        
        capitalCity.add("Sacramento");

        capitalCity.add("Salem");

        capitalCity.add("Olympia");

        
        capitalCity.add("Boise"); // Idaho's capital
        capitalCity.add("Juneau"); // Alaska's capital

        // Show me how you can find out the length/size of the ArrayList.
        System.out.println("The size of the capitalCity ArrayList is: " + capitalCity.size());

        // Using a for loop, print out the contents of the ArrayList
        System.out.println("\nContents of the capitalCity ArrayList:");
        for (int i = 0; i < capitalCity.size(); i++) {
            System.out.println(capitalCity.get(i));
        }
    }
}
