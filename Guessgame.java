import java.util.Random;
import java.util.Scanner;
import java.lang.Math;

public class GuessGame {
	
	public static void main(String[] args) {
		
		int usernumber;
		int difference;
		System.out.println("I'm thinking of a number between 1 and 100");
		System.out.println("Can you guess what it is");
		Scanner in = new Scanner(System.in);
		usernumber = in.nextInt();
		Random random = new Random();
		int number = random.nextInt(100) + 1;
		difference = number - usernumber;
		int missedby = Math.abs(difference);
		
		System.out.println("You missed by " + missedby);
		System.out.println("My number was " + number);
		
		   
	} 
}
 
