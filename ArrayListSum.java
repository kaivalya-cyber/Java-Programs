// Name: Kaivalya Singh
// Student ID: 1085058
//This Java program demonstrates summing elements within ArrayLists using custom methods.


import java.util.List; 
import java.util.ArrayList; 

public class ArrayListSum {
    // Declares a private static integer array named 'sum' and initializes it with values from 1 to 9.
    private static int[] sum = {1, 2, 3, 4, 5, 6, 7, 8, 9};

    // Declares a private static double array named 'sum1' and initializes it with double values.
    private static double[] sum1 = {11.0, 12.0, 13.0, 14.0, 15.0, 16.0, 17.0, 18.0, 19.0};

   
    public static int sumList(List<Integer> list) {
        int total = 0; // Initializes a variable 'total' to store the sum, starting at 0.
        // Loops through each element in the list using a traditional for loop.
        for (int i = 0; i < list.size(); i++)
            total += list.get(i); // Adds the current element to the 'total'.
        return total; // Returns the final calculated total.
    }

    
    public static int sumDoubleList(List<Double> list) {
        int totals = 0; // Initializes a variable 'totals' to store the sum, starting at 0.
        // Loops through each element in the list using a traditional for loop.
        for (int j = 0; j < list.size(); j++)
            totals += list.get(j); // Adds the current double element to the 'totals'.
        return totals; // Returns the final calculated total (note: this will be an integer).
    }

    
    public static void main(String[] args) {
        // Creates a new ArrayList to hold Integer objects.
        List<Integer> numbers = new ArrayList<>();
        // Populates the 'numbers' ArrayList with elements from the 'sum' array using an enhanced for loop.
        for (int num : sum) {
            numbers.add(num);
        }
        // Calls the sumList method to calculate the sum of integers and stores the result.
        int total = sumList(numbers);
        // Prints the calculated total sum of integers to the console.
        System.out.println("The total is: " + total);

        // Creates a new ArrayList to hold Double objects.
        List<Double> number = new ArrayList<>();
        // Populates the 'number' ArrayList with elements from the 'sum1' array using an enhanced for loop.
        for (double num : sum1) {
            number.add(num);
        }
        // Calls the sumDoubleList method to calculate the sum of doubles and stores the result.
        // Note: The result will be an integer due to the method's return type.
        int totals = sumDoubleList(number);
        // Prints the calculated total sum of doubles (as an integer) to the console.
        System.out.println("The total is: " + totals);
    }
}
// Attempting to rename both methods to sumList results in a compilation error because
// Java does not allow method overloading based solely on the return type.
// If you were to uncomment the second sumList method,
// it would result in a "method already defined" error message.
