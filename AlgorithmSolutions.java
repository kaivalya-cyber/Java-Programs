// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This program search methods to find a number in a unsorted and sorted list

import java.util.Arrays;

public class AlgorithmSolutions {

    
    public String sequentialSearch(int[] list, int target) {
        int comparisons = 0;
        for (int i = 0; i < list.length; i++) {
            comparisons++; // Increment comparison count for each element checked
            if (list[i] == target) {
                return "Found at index " + i + " after " + comparisons + " comparisons";
            }
        }
        return "Target " + target + " not found after " + comparisons + " comparisons";
    }

   
    public String binarySearch(int[] list, int target) {
        int low = 0;
        int high = list.length - 1;
        int comparisons = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2; // To prevent potential integer overflow
            comparisons++; // Increment comparison count for each mid-point check

            if (list[mid] == target) {
                return "Found at index " + mid + " after " + comparisons + " comparisons";
            } else if (list[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return "Target " + target + " not found after " + comparisons + " comparisons";
    }

    public static void main(String[] args) {
        AlgorithmSolutions solver = new AlgorithmSolutions();
        CardShuffler shuffler = new CardShuffler(); // Instantiate CardShuffler

        // --- Problem 1: Card Shuffling ---
        System.out.println("--- Problem 1: Card Shuffling ---");
        int[] deck = new int[52];
        for (int i = 0; i < 52; i++) {
            deck[i] = i + 1; // Populate deck with cards 1 to 52
        }

        System.out.println("Original Deck:");
        System.out.println(Arrays.toString(deck));

        shuffler.shuffle(deck); // Use the shuffle method from CardShuffler

        System.out.println("\nShuffled Deck:");
        System.out.println(Arrays.toString(deck));
        System.out.println("The shuffled deck should be different from the original.");

        System.out.println("\n-----------------------------------\n");

        // --- Problem 2: Search Algorithms ---
        System.out.println("--- Problem 2: Search Algorithms ---");
        int[] unsortedList = {67, 12, 89, 43, 21, 90, 32, 78, 10, 56, 34, 22, 11, 99, 50, 31, 5, 72, 8, 46};
        int[] sortedList = {5, 8, 10, 11, 12, 21, 22, 31, 32, 34, 43, 46, 50, 56, 67, 72, 78, 89, 90, 99};

        System.out.println("Unsorted List: " + Arrays.toString(unsortedList));
        System.out.println("Sorted List: " + Arrays.toString(sortedList));

        // Test with target = 50
        int target1 = 50;
        System.out.println("\nSearching for target: " + target1);
        System.out.println("Sequential Search: " + solver.sequentialSearch(unsortedList, target1));
        System.out.println("Binary Search: " + solver.binarySearch(sortedList, target1));

        // Test with target = 46
        int target2 = 46;
        System.out.println("\nSearching for target: " + target2);
        System.out.println("Sequential Search: " + solver.sequentialSearch(unsortedList, target2));
        System.out.println("Binary Search: " + solver.binarySearch(sortedList, target2));
    }
}
