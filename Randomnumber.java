import java.util.Random;
import java.util.Scanner; 

public class GuessGame {

    public static void main(String[] args) {

       
        Random random = new Random();
        int randomNumber = random.nextInt(100) + 1; 

      

       
        System.out.println("I'm thinking of a number between 1 and 100 (including both).");
        System.out.print("Can you guess what it is? ");

        
        Scanner in = new Scanner(System.in);
        int userGuess = in.nextInt(); 
       

       
        System.out.println("Type a number: " + userGuess);
        System.out.println("Your guess is: " + userGuess);

        
        System.out.println("The number I was thinking of is: " + randomNumber);

        

        int difference = Math.abs(userGuess - randomNumber);

       
        System.out.println("You were off by: " + difference);
    }
}
