import java.util.Scanner; 

public class GradeCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a Scanner object for input

        // This while loop will keep the program running until the user types "0" for the student name.
        while (true) {
            System.out.print("Name of Student: (Enter 0 to quit) ");
            String studentName = scanner.nextLine(); // Read the student's name

            
            if (studentName.equals("0")) {
                System.out.println("Exiting program. Goodbye!");
                break; // Exit the while loop
            }

            int homeworkScore;
            // Loop to ensure valid homework score input (0-50)
            while (true) {
                System.out.print("Total scores for Homework (out of 50): ");
                // Use a try-catch block to handle non-integer input
                try {
                    homeworkScore = Integer.parseInt(scanner.nextLine());
                    if (homeworkScore >= 0 && homeworkScore <= 50) {
                        break; // Valid input, exit loop
                    } else {
                        System.out.println("Invalid input. Homework score must be between 0 and 50.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a whole number for homework score.");
                }
            }

            int midtermScore;
            // Loop to ensure valid midterm score input (0-200)
            while (true) {
                System.out.print("Total scores for Midterm (out of 200): ");
                try {
                    midtermScore = Integer.parseInt(scanner.nextLine());
                    if (midtermScore >= 0 && midtermScore <= 200) {
                        break; // Valid input, exit loop
                    } else {
                        System.out.println("Invalid input. Midterm score must be between 0 and 200.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a whole number for midterm score.");
                }
            }

            int labScore;
            // Loop to ensure valid lab score input (0-100)
            while (true) {
                System.out.print("Total scores for Lab (out of 100): ");
                try {
                    labScore = Integer.parseInt(scanner.nextLine());
                    if (labScore >= 0 && labScore <= 100) {
                        break; // Valid input, exit loop
                    } else {
                        System.out.println("Invalid input. Lab score must be between 0 and 100.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a whole number for lab score.");
                }
            }

            int finalScore;
            // Loop to ensure valid final score input (0-150)
            while (true) {
                System.out.print("Total scores for Final (out of 150): ");
                try {
                    finalScore = Integer.parseInt(scanner.nextLine());
                    if (finalScore >= 0 && finalScore <= 150) {
                        break; // Valid input, exit loop
                    } else {
                        System.out.println("Invalid input. Final score must be between 0 and 150.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a whole number for final score.");
                }
            }

            // Calculate the total score for the class
            int totalScore = homeworkScore + midtermScore + labScore + finalScore;

            // Display the total score (out of 500)
            System.out.println("Total scores for the class (out of 500): " + totalScore);

            String grade;
            // Calculate the percentage
            double percentage = (totalScore / 500.0) * 100; // Use 500.0 to ensure floating-point division

            

            // Determine the grade using if-else if-else statements
            if (percentage >= 90) {
                grade = "A";
            } else if (percentage >= 80) {
                grade = "B";
            } else if (percentage >= 70) {
                grade = "C";
            } else if (percentage >= 60) {
                grade = "D";
            } else {
                grade = "F";
            }

            
            System.out.println(studentName + " got a(n) " + grade + " for this class");
            System.out.println(); 
        }
    }
}
//For a grade calculator that assigns grades based on score ranges, if/else if/else statements generally work better.

//Readability: The conditions score >= 90, score >= 80 && score < 90, etc., are very clear and directly map to how we define grade ranges.

//Directness: if/else directly handles range-based conditions without needing intermediate calculations (like score / 10 for a switch statement).

//Flexibility: If your grading system had more complex logic (e.g., factoring in attendance or extra credit in a non-linear way), if/else could easily accommodate those additional conditions.
