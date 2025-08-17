// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This program uses methods to mimic a royal flush
class CardHighAceRank {
    // RANKS array with Ace at the end (highest value).
    public static final String[] RANKS = {
        null, "2", "3", "4", "5", "6", "7", "8",
        "9", "10", "Jack", "Queen", "King", "Ace"
    };
    public static final String[] SUITS = {
        "Clubs", "Diamonds", "Hearts", "Spades"
    };

    private final int rank; // 2=1, ..., 10=9, J=10, Q=11, K=12, A=13
    private final int suit;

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
}


public class Question3 {

   
    public static boolean isFlush(CardHighAceRank[] hand) {
        if (hand == null || hand.length == 0) {
            return false;
        }
        int firstSuit = hand[0].getSuit();
        for (int i = 1; i < hand.length; i++) {
            if (hand[i].getSuit() != firstSuit) {
                return false;
            }
        }
        return true;
    }

  
    public static boolean hasRoyal(CardHighAceRank[] hand) {
        // A royal flush must have exactly 5 cards.
        if (hand == null || hand.length != 5) {
            return false;
        }

       
        if (!isFlush(hand)) {
            return false;
        }

       
        boolean has10 = false;
        boolean hasJack = false;
        boolean hasQueen = false;
        boolean hasKing = false;
        boolean hasAce = false;

        
        for (CardHighAceRank card : hand) {
            switch (card.getRank()) {
                case 9:  has10 = true; break;   
                case 10: hasJack = true; break;  
                case 11: hasQueen = true; break; 
                case 12: hasKing = true; break;  
                case 13: hasAce = true; break;   
            }
        }

       
        return has10 && hasJack && hasQueen && hasKing && hasAce;
    }

    public static void main(String[] args) {
        System.out.println("--- Testing Question 3: hasRoyal ---");
        System.out.println();

       
        CardHighAceRank[] royalFlushHand = {
            new CardHighAceRank(13, 3), 
            new CardHighAceRank(12, 3), 
            new CardHighAceRank(11, 3),
            new CardHighAceRank(10, 3), 
            new CardHighAceRank(9, 3)   
        };
        System.out.println("Hand 1 is a Royal Flush: " + hasRoyal(royalFlushHand));

        // Test Case 2: A flush, but not royal (a "straight flush")
        CardHighAceRank[] straightFlushHand = {
            new CardHighAceRank(8, 1), 
            new CardHighAceRank(7, 1), 
            new CardHighAceRank(6, 1),
            new CardHighAceRank(5, 1), 
            new CardHighAceRank(4, 1)  
        };
        System.out.println("Hand 2 is a Royal Flush: " + hasRoyal(straightFlushHand));

        // Test Case 3: Correct ranks, but not a flush
        CardHighAceRank[] notAFlushHand = {
            new CardHighAceRank(13, 3), 
            new CardHighAceRank(12, 2), 
            new CardHighAceRank(11, 3), 
            new CardHighAceRank(10, 3), 
            new CardHighAceRank(9, 3)   
        };
        System.out.println("Hand 3 is a Royal Flush: " + hasRoyal(notAFlushHand));
       
    }
}
