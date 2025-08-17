import java.util.Scanner;

public class RemainderOperater {

    public static void main(String[] args) {
		
		int seconds;
		int hours;
		int minutes; 
		int hoursremainder;
		double minutesremainder;
		
		System.out.println("Enter the number of seconds:");
		Scanner in = new Scanner(System.in);

        
        seconds = in.nextInt();
        hours = seconds / 86400;
        
        hours = seconds / 3600; 
        int remainingSecondsAfterHours = seconds % 3600; 

        minutes = remainingSecondsAfterHours / 60; 
        int finalSeconds = remainingSecondsAfterHours % 60; 
        
        System.out.printf("%d seconds = %d hours, %d minutes, and %d seconds\n",
                          seconds, hours, minutes, finalSeconds);
	
	
	}
}		
		
