// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This program uses classes to project objects as parameters

class Point {
    public int x;
    public int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

public class ObjectParameterPassing {

    // riddle method: Demonstrates pass-by-value for primitive int and pass-by-reference for Point object.
    
    
    public static int riddle(int x, Point p) {
        
        // This line modifies the LOCAL copy of 'x' within the riddle method.
        // It does NOT affect the 'x' variable in the main method.
        
        x = x + 7;

        // This line calculates a sum using the local 'x' and the fields of the Point object 'p'.
        
        
        return x + p.x + p.y;
    }

    public static void main(String[] args) {
        
        // Declare and initialize an integer variable 'x'.
        // This 'x' is local to the main method.
        
        int x = 5;

        // Create a new Point object on the heap and assign its reference to 'blank'.
        // 'blank' is a reference variable, also local to the main method.
        
        Point blank = new Point(1, 2);

        // Call the riddle method.
        // The value of main's 'x' (5) is copied to riddle's 'x'.
        
        
        System.out.println(riddle(x, blank)); // Output will be 15
        
        // Calculation: (5 + 7) + 1 + 2 = 12 + 1 + 2 = 15

        // Print the value of main's 'x'.
        
        
        System.out.println(x);              

        // Print the x-coordinate of the 'blank' Point object.
        
        
        System.out.println(blank.x);        

        
        // Print the y-coordinate of the 'blank' Point object.
        
        System.out.println(blank.y);      
    }

  
     // Is the 'blank' object mutable or immutable? How can you tell?
     // The 'blank' object (an instance of the Point class) is MUTABLE.
     
     // How to tell:
     // A class is considered mutable if its internal state (its fields) can be changed after the object has been created.
     // In the case of java.awt.Point (which this exercise implies), its 'x' and 'y' fields are public and can be directly assigned new values (e.g., blank.x = 10;).
     // If the 'riddle' method contained a line like 'p.x = 99;', then after the call, 'blank.x' in 'main' would also be 99,
     // demonstrating that the object's state can be changed through its reference.
     // Immutable objects, like String, do not allow their content to be changed; any "modification"
     // operation on an immutable object actually results in a new object being created.
    
}
