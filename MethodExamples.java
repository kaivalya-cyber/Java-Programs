// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This program illustrates the difference between static and instance methods.
public class MethodExamples {

    // Example of an instance method: requires an object to be called
    public boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    // Example of a static method: called directly on the class
    public static int getDaysInMonth(int month, int year) {
        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12: return 31;
            case 4: case 6: case 9: case 11: return 30;
            case 2: return (new MethodExamples().isLeapYear(year)) ? 29 : 28; // Using instance method here for demonstration
            default: System.out.println("Invalid month: " + month); return -1;
        }
    }

    public static void main(String[] args) {
        System.out.println("--- Demonstrating Static vs. Instance Methods ---");

        // Calling an instance method requires creating an object
        MethodExamples me = new MethodExamples();
        System.out.println("Is 2024 a leap year (instance method)? " + me.isLeapYear(2024));

        // Calling a static method directly on the class
        System.out.println("Days in February 2023 (static method): " + MethodExamples.getDaysInMonth(2, 2023));
        System.out.println("Days in February 2024 (static method): " + MethodExamples.getDaysInMonth(2, 2024));
    }
}
