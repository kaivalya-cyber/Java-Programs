// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This program defines a Date class and demonstrates its usage.
public class Date {
    private int year;
    private int month;
    private int day;

    public Date() {
        this.year = 2000;
        this.month = 1;
        this.day = 1;
        System.out.println("Date object created with default date: " + this.month + "/" + this.day + "/" + this.year);
    }

    public Date(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
        System.out.println("Date object created with custom date: " + this.month + "/" + this.day + "/" + this.year);
    }

    public void printDate() {
        System.out.println("Date: " + this.month + "/" + this.day + "/" + this.year);
    }

    public static void main(String[] args) {
        System.out.println("--- Demonstrating Date Class ---");
        // Create a Date object for a birthday (e.g., July 8, 1990)
        Date birthday = new Date(2010, 5, 21);
        birthday.printDate();

        // Create a Date object using the default constructor
        Date today = new Date();
        today.printDate();
    }
}
