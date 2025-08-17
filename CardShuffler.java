import java.util.Random;

public class CardShuffler {
	 public static void main(String[] args) {

    private Random random = new Random(); // Use a single Random instance

   
    private int randomInt(int low, int high) {
        // Ensure low is not greater than high
        if (low > high) {
            throw new IllegalArgumentException("Low cannot be greater than high.");
        }
        // nextInt(n) returns a random int between 0 (inclusive) and n (exclusive)
        // So, high - low + 1 gives the range size, then add low to shift it.
        return random.nextInt(high - low + 1) + low;
    }

    
    private void swapCards(int[] arr, int i, int j) {
        // Basic check for valid indices (optional, but good practice)
        if (i < 0 || i >= arr.length || j < 0 || j >= arr.length) {
            System.err.println("Warning: Attempted to swap with out-of-bounds index.");
            return;
        }
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public void shuffle(int[] deck) {
        // Iterate from the first element to the second-to-last element
        for (int i = 0; i < deck.length - 1; i++) {
            // Choose a random number between i (inclusive) and length - 1 (inclusive)
            int randomIndex = randomInt(i, deck.length - 1);
            // Swap the ith card and the randomly-chosen card
            swapCards(deck, i, randomIndex);
        
	        }
        }
    }
}
