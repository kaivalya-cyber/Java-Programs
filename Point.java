// Name: Kaivalya Singh
// Student ID: 1085058


// Point.java


public class Point {
    private int x; // The x-coordinate of the point.
    private int y; // The y-coordinate of the point.

   
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    
    public int getX() {
        return x;
    }

    
    public int getY() {
        return y;
    }

   
    public String toString() { 
        return "Point(x=" + x + ", y=" + y + ")";
    }
}
