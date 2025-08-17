import java.util.Scanner;

	 class day {
	
		public static void main(String[] args) {
			

			boolean needsMoreInput;
			int x;
			
			do {
			Scanner input = new Scanner(System.in);
			System.out.print("Enter a number(1-7): "); 
			x = input.nextInt();
			
			if (x == 1) { 
				System.out.println("It is monday");
				needsMoreInput = false;
				} else if (x == 2) {
				System.out.println("It is tuesday");
				needsMoreInput = false;
				} else if (x == 3) {
				System.out.println("It is wednesday");
				needsMoreInput = false;
				} else if (x == 4) {
				System.out.println("It is thursday");
				needsMoreInput = false;
				} else if (x == 5) {
				System.out.println("It is friday");
				needsMoreInput = false;
				} else if (x == 6) {
				System.out.println("It is saturday");
				needsMoreInput = false;
				} else if (x == 7) {
				System.out.println("It is sunday");
				needsMoreInput = false;
				} else {
				System.out.println("Please enter a valid number");
			    needsMoreInput = true ;
				}
			} while (needsMoreInput);
		}
	}
	//using switch and default
		// int day = 7;
    //switch (day) {
        //case 1:
            //System.out.println("Monday");
            //break;
        //default:
            //System.out.println("Invalid day");
    //}					
					
								
											
										
												
												
				
						
			
			
