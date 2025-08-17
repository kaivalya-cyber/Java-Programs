// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This program illustrates the difference between static and instance methods.


class CardHighAceCompare {

    // Original RANKS and SUITS from the textbook
    public static final String[] RANKS = {
        null, "Ace", "2", "3", "4", "5", "6", "7",
        "8", "9", "10", "Jack", "Queen", "King"
    };
    public static final String[] SUITS = {
        "Clubs", "Diamonds", "Hearts", "Spades"
    };

    final int rank; // Ace=1, 2=2, ..., King=13
    final int suit; // Clubs=0, Diamonds=1, Hearts=2, Spades=3

    public CardHighAceCompare(int rank, int suit) {
        this.rank = rank;
        this.suit = suit;
    }

    public int getRank() {
        return this.rank;
    }

    public int getSuit() {
        return this.suit;
    }

    public String toString() {
        return RANKS[this.rank] + " of " + SUITS[this.suit];
    }

    public int compareTo(CardHighAceCompare that) {
        // First, compare suits as before
        if (this.suit < that.suit) {
            return -1;
        }
        if (this.suit > that.suit) {
            return 1;
        }

        // Now, compare ranks with special handling for Aces
        boolean thisIsAce = (this.rank == 1);
        boolean thatIsAce = (that.rank == 1);

        if (thisIsAce && !thatIsAce) {
            return 1; // This Ace is higher than any non-Ace
        }
        if (!thisIsAce && thatIsAce) {
            return -1; // The other Ace is higher than this non-Ace
        }

        // If both are Aces or neither are Aces, use the default rank comparison
        if (this.rank < that.rank) {
            return -1;
        }
        if (this.rank > that.rank) {
            return 1;
        }

        return 0;
    }
}



class CardHighAceRank {

    // Modified RANKS array to place Ace at the end, giving it the highest index.
    public static final String[] RANKS = {
        null, "2", "3", "4", "5", "6", "7", "8",
        "9", "10", "Jack", "Queen", "King", "Ace"
    };
    public static final String[] SUITS = {
        "Clubs", "Diamonds", "Hearts", "Spades"
    };

    private final int rank; // 2=1, 3=2, ..., King=12, Ace=13
    private final int suit; // Clubs=0, Diamonds=1, Hearts=2, Spades=3

    public CardHighAceRank(int rank, int suit) {
        this.rank = rank;
        this.suit = suit;
    }
    
    public int getRank() {
        return this.rank;
    }

    public int getSuit() {
        return this.suit;
    }

    public String toString() {
        return RANKS[this.rank] + " of " + SUITS[this.suit];
    }

    public int compareTo(CardHighAceRank that) {
        // Suit comparison is not required by the question, but is good practice.
        // We will focus only on rank to test the new Ace-high ordering.
        if (this.rank < that.rank) {
            return -1;
        }
        if (this.rank > that.rank) {
            return 1;
        }
        return 0;
    }
}



public class Question1 {
    public static void main(String[] args) {
        System.out.println("--- Testing Question 1 ---");
        System.out.println();

        // --- Test Approach 1: Modifying compareTo ---
        System.out.println("Approach 1: Modifying the compareTo method");
       
        CardHighAceCompare ace1 = new CardHighAceCompare(1, 3);
        CardHighAceCompare king1 = new CardHighAceCompare(13, 3);

        System.out.println("Comparing " + ace1 + " with " + king1);
        int result1 = ace1.compareTo(king1);
        if (result1 > 0) {
            System.out.println("Result: " + ace1 + " is higher.");
        } else if (result1 < 0) {
            System.out.println("Result: " + king1 + " is higher.");
        } else {
            System.out.println("Result: The cards are equal in rank.");
        }
        System.out.println("-------------------------------------------");
        System.out.println();


        // --- Test Approach 2: Modifying the RANKS array ---
        System.out.println("Approach 2: Modifying the RANKS array");
       
        CardHighAceRank ace2 = new CardHighAceRank(13, 3); // Ace of Spades
        CardHighAceRank king2 = new CardHighAceRank(12, 3); // King of Spades

        System.out.println("Comparing " + ace2 + " with " + king2);
        int result2 = ace2.compareTo(king2);
        if (result2 > 0) {
            System.out.println("Result: " + ace2 + " is higher.");
        } else if (result2 < 0) {
            System.out.println("Result: " + king2 + " is higher.");
        } else {
            System.out.println("Result: The cards are equal in rank.");
        }
        System.out.println("-------------------------------------------");
    }
}
