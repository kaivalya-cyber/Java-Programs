// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This program shffles deck using two different methods

import java.util.Random; // Import the Random class

class Card {
    private int rank; // 1-13 (Ace to King)
    private int suit; // 0-3 (Clubs, Diamonds, Hearts, Spades - or your preferred order)

    public Card(int rank, int suit) {
        this.rank = rank;
        this.suit = suit;
    }

    public int getRank() {
        return rank;
    }

    public int getSuit() {
        return suit;
    }

   

    public String toString() {
        String[] ranks = {"", "Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King"};
        String[] suits = {"Clubs", "Diamonds", "Hearts", "Spades"};
        return ranks[this.rank] + " of " + suits[this.suit];
    }

    
    public int compareTo(Card other) {
        if (this.rank != other.rank) {
            return this.rank - other.rank;
        }
        return this.suit - other.suit;
    }
}


public class Deck {
    private Card[] cards; // Instance variable to hold the array of Card objects
    private static Random random = new Random(); // Class variable for Random object, for efficiency

    // Constructor to initialize an empty deck with 'n' card slots
    public Deck(int n) {
        this.cards = new Card[n];
    }

    // Constructor to create and populate a standard 52-card deck
    public Deck() {
        this.cards = new Card[52];
        int index = 0;
        // Nested loops to create all 52 cards (4 suits * 13 ranks)
        for (int suit = 0; suit <= 3; suit++) {
            for (int rank = 1; rank <= 13; rank++) {
                this.cards[index] = new Card(rank, suit);
                index++;
            }
        }
    }

    // Getter for the cards array (though direct access is often discouraged in favor of methods)
    public Card[] getCards() {
        return this.cards;
    }

    // Prints the cards in the deck
    public void print() {
        for (Card card : this.cards) {
            System.out.println(card);
        }
    }

    // Implements the shuffling algorithm
    public void shuffle() {
        // Traverse the deck from the first card up to the second-to-last card
        for (int i = 0; i < cards.length - 1; i++) {
            // Choose a random number between i (current index) and cards.length - 1 (last index)
            // The range for randomInt is inclusive
            int randomIndex = randomInt(i, cards.length - 1);
            // Swap the card at the current index 'i' with the card at 'randomIndex'
            swapCards(i, randomIndex);
        }
    }

   
    private static int randomInt(int low, int high) {
        // Using the class variable 'random' to avoid creating new Random objects
        return random.nextInt(high - low + 1) + low;
    }

    // Helper method to swap two cards in the deck's array
    // It's an instance method because it modifies the 'cards' instance variable
    private void swapCards(int i, int j) {
        Card temp = this.cards[i]; // Store card at index 'i'
        this.cards[i] = this.cards[j]; // Move card from index 'j' to 'i'
        this.cards[j] = temp;         // Move original card from 'i' to 'j'
    }

    // Main method to test the Deck and shuffle functionality
    public static void main(String[] args) {
        // Create a new standard 52-card deck
        Deck deck = new Deck();

        System.out.println("Original Deck:");
        deck.print(); // Print the original, ordered deck

        System.out.println("\nShuffling the Deck...");
        deck.shuffle(); // Shuffle the deck

        System.out.println("\nShuffled Deck:");
        deck.print(); // Print the shuffled deck
    }
}
