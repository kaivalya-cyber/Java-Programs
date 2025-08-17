// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This program uses arrays to determine which number in an array is the largest


public class IndexOfMax {

   
    public static String indexOfMax(int[] arr) {
        // Handle the case where the array is empty
        if (arr == null || arr.length == 0) {
            return "The array is empty.";
        }

        // Initialize maxValue with the first element and maxIndex with 0
        int maxValue = arr[0];
        int maxIndex = 0;

        // Iterate through the array starting from the second element
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > maxValue) {
                maxValue = arr[i];
                maxIndex = i;
            }
        }

        return "The largest value in the array is " + maxValue + ", located at index " + maxIndex + ".";
    }

    // Main method for testing this specific utility
    public static void main(String[] args) {
        System.out.println("--- Testing IndexOfMaxUtility ---");
        int[] arr1 = {1, 2, 3, 4, 5};
        System.out.println("Input: {1,2,3,4,5} => Output: " + indexOfMax(arr1));

        int[] arr2 = {3, 4, 89, 65, 34};
        System.out.println("Input: {3,4,89,65,34} => Output: " + indexOfMax(arr2));

        int[] arr3 = {};
        System.out.println("Input: {} => Output: " + indexOfMax(arr3));

        int[] arr4 = {10};
        System.out.println("Input: {10} => Output: " + indexOfMax(arr4));

        int[] arr5 = {-5, -1, -10};
        System.out.println("Input: {-5,-1,-10} => Output: " + indexOfMax(arr5));
    }
}
