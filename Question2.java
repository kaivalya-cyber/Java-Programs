// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This program uses methods to simulate a flush
class Card {
    public static final String[] RANKS = {
        null, "Ace", "2", "3", "4", "5", "6", "7",
        "8", "9", "10", "Jack", "Queen", "King"
    };
    public static final String[] SUITS = {
        "Clubs", "Diamonds", "Hearts", "Spades"
    };

    final int rank;
    final int suit;

    public Card(int rank, int suit) {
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



public class Question2 {

    
    public static int hasFlush(Card[] hand) {
        
        if ( hand.length == 0) {
            return 0;
        }

      
        int firstSuit = hand[0].getSuit();

        
        for (int i = 1; i < hand.length; i++) {
            if (hand[i].getSuit() != firstSuit) {
                
                return 0;
            }
        }

       
        return 1;
    }

    public static void main(String[] args) {
        System.out.println("--- Testing Question 2: hasFlush ---");
        System.out.println();

       
        Card[] flushHand = new Card[5];
        flushHand[0] = new Card(1, 2);  
        flushHand[1] = new Card(10, 2);
        flushHand[2] = new Card(5, 2);  
        flushHand[3] = new Card(12, 2);
        flushHand[4] = new Card(3, 2);  

        System.out.print("Hand 1: [");
        for(int i=0; i<flushHand.length; i++){
            System.out.print(flushHand[i] + (i == flushHand.length - 1 ? "" : ", "));
        }
        System.out.println("]");
        
        int result1 = hasFlush(flushHand);
        System.out.println("Is this hand a flush?: " + result1);
        
        System.out.println();

      
        Card[] nonFlushHand = new Card[5];
        nonFlushHand[0] = new Card(1, 2);  
        nonFlushHand[1] = new Card(10, 2); 
        nonFlushHand[2] = new Card(5, 3);  
        nonFlushHand[3] = new Card(12, 2);
        nonFlushHand[4] = new Card(3, 2);  
        
        System.out.print("Hand 2: [");
        for(int i=0; i<nonFlushHand.length; i++){
            System.out.print(nonFlushHand[i] + (i == nonFlushHand.length - 1 ? "" : ", "));
        }
        System.out.println("]");

        int result2 = hasFlush(nonFlushHand);
        System.out.println("Is this hand a flush?: " + result2);
        
    }
}
