// Filename: ArrayProblems.java
// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This program uses arrays and methods to find specific patterns in numbers
public class ArrayProblems {

   
    public boolean has77(int[] nums) {
        // Iterate through the array up to the second to last element
        // to check for adjacent 7s (i and i+1)
        for (int i = 0; i < nums.length - 1; i++) {
            // Check if the current element and the next element are both 7
            if (nums[i] == 7 && nums[i+1] == 7) {
                return true; // Found two 7s next to each other
            }
        }

        // Iterate through the array up to the third to last element
        // to check for 7s separated by one element (i and i+2)
        for (int i = 0; i < nums.length - 2; i++) {
            // Check if the current element and the element two positions ahead are both 7,
            // with any number in between (nums[i+1] can be anything)
            if (nums[i] == 7 && nums[i+2] == 7) {
                return true; // Found two 7s separated by one element
            }
        }

        // If no such pattern is found after checking both conditions, return false
        return false;
    }


    public int sum13(int[] nums) {
        int sum = 0; // Initialize the sum

        // Handle the case of an empty array immediately
        if (nums.length == 0) {
            return 0;
        }

        // Iterate through the array
        for (int i = 0; i < nums.length; i++) {
            // If the current number is 13, skip it
            if (nums[i] == 13) {
                // If there's a number immediately after 13, skip that too by incrementing i
                // This ensures the element at i+1 is also skipped in the next iteration
                if (i + 1 < nums.length) {
                    i++;
                }
                continue; // Move to the next iteration, effectively skipping 13 and the number after it
            }
            // If the number is not 13 and not immediately after a 13 (due to the above logic), add it to the sum
            sum += nums[i];
        }

        return sum; // Return the calculated sum
    }

    public static void main(String[] args) {
        ArrayProblems solver = new ArrayProblems();

        // --- Test cases for has77 ---
        System.out.println("--- Testing has77 ---");
        
        System.out.println("has77([1, 7, 7]) → " + solver.has77(new int[]{1, 7, 7}));         // Expected: true
        
        System.out.println("has77([1, 7, 1, 7]) → " + solver.has77(new int[]{1, 7, 1, 7}));     // Expected: true
        
        System.out.println("has77([1, 7, 1, 1, 7]) → " + solver.has77(new int[]{1, 7, 1, 1, 7})); // Expected: false
        
        System.out.println("has77([7, 7, 1, 2]) → " + solver.has77(new int[]{7, 7, 1, 2}));     // Expected: true
        
        System.out.println("has77([7, 1, 7, 1]) → " + solver.has77(new int[]{7, 1, 7, 1}));     // Expected: true
        
        System.out.println("has77([1, 2, 3, 4]) → " + solver.has77(new int[]{1, 2, 3, 4}));     // Expected: false
        
        System.out.println("has77([]) → " + solver.has77(new int[]{}));                     // Expected: false
        
        System.out.println("has77([7]) → " + solver.has77(new int[]{7}));                   // Expected: false
        
        System.out.println("has77([7, 1]) → " + solver.has77(new int[]{7, 1}));             // Expected: false
        
        System.out.println("has77([1, 7]) → " + solver.has77(new int[]{1, 7}));             // Expected: false


        System.out.println("\n--- Testing sum13 ---");
        // --- Test cases for sum13 ---
        
        System.out.println("sum13([1, 2, 2, 1]) → " + solver.sum13(new int[]{1, 2, 2, 1}));         // Expected: 6
        
        System.out.println("sum13([1, 1]) → " + solver.sum13(new int[]{1, 1}));                     // Expected: 2
        
        System.out.println("sum13([1, 2, 2, 1, 13]) → " + solver.sum13(new int[]{1, 2, 2, 1, 13})); // Expected: 6
        
        System.out.println("sum13([13, 1, 2, 13, 2, 1, 13]) → " + solver.sum13(new int[]{13, 1, 2, 13, 2, 1, 13})); // Expected: 3
        
        System.out.println("sum13([]) → " + solver.sum13(new int[]{}));                             // Expected: 0
        
        System.out.println("sum13([13]) → " + solver.sum13(new int[]{13}));                         // Expected: 0
        
        System.out.println("sum13([13, 1]) → " + solver.sum13(new int[]{13, 1}));                   // Expected: 0
        
        System.out.println("sum13([5, 13, 2, 3]) → " + solver.sum13(new int[]{5, 13, 2, 3}));       // Expected: 8
        
        System.out.println("sum13([13, 0, 13]) → " + solver.sum13(new int[]{13, 0, 13}));           // Expected: 0
    }
}
