// Define the Rectangle class based on the provided UML diagram.
public class Rectangle {

    // Private instance variables for length and width.
    private double length;
    private double width;

    // Private static variable to keep track of the number of Rectangle objects created.
    private static int numRect = 0;

    
    public Rectangle() {
        this.length = 0.0;
        this.width = 0.0;
        numRect++; // Increment the static counter each time a new Rectangle object is created.
    }

    
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
        numRect++; // Increment the static counter each time a new Rectangle object is created.
    }

   
    public double getLength() {
        return length;
    }

   
    public void setLength(double length) {
        this.length = length;
    }

  
    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    
    public static int getNumRect() {
        return numRect;
    }

   
    public double getArea() {
        return length * width;
    }

    
    public boolean isSquare() {
        
        if (width == length) {
            return true; 
        } else {
            return false; 
        }
    }

    public static void main(String[] args) {
        System.out.println("--- Testing Rectangle Class ---");

        // Create 3 Rectangle objects with specified dimensions.
        Rectangle rect1 = new Rectangle(7, 4); // length 7, width 4
        Rectangle rect2 = new Rectangle(99, 99); // length 99, width 99 (a square)
        Rectangle rect3 = new Rectangle(191.2, 10.8); // length 191.2, width 10.8

        // Test methods for Rectangle 1
        System.out.println("\n--- Rectangle 1 (Length: " + rect1.getLength() + ", Width: " + rect1.getWidth() + ") ---");
        System.out.println("Area: " + rect1.getArea());
        System.out.println("Is Square: " + rect1.isSquare());

        // Test methods for Rectangle 2
        System.out.println("\n--- Rectangle 2 (Length: " + rect2.getLength() + ", Width: " + rect2.getWidth() + ") ---");
        System.out.println("Area: " + rect2.getArea());
        System.out.println("Is Square: " + rect2.isSquare());

        // Test methods for Rectangle 3
        System.out.println("\n--- Rectangle 3 (Length: " + rect3.getLength() + ", Width: " + rect3.getWidth() + ") ---");
        System.out.println("Area: " + rect3.getArea());
        System.out.println("Is Square: " + rect3.isSquare());

        // Test the static getNumRect method
        System.out.println("\n--- Overall Statistics ---");
        System.out.println("Total number of Rectangles created: " + Rectangle.getNumRect());
    }
}
