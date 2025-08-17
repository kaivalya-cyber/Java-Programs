// Main.java (Combined)

import java.util.ArrayList; // For dynamic arrays
import java.util.Random;    // For generating random numbers

class Point { // Changed to default access (package-private) as it's in the same file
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


class Rectangle { // Changed to default access (package-private)
    private int x;      // The x-coordinate of the top-left corner.
    private int y;      // The y-coordinate of the top-left corner.
    private int width;  // The width of the rectangle.
    private int height; // The height of the rectangle.

   
    public Rectangle(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

   
    public int getWidth() {
        return width;
    }

    
    public int getHeight() {
        return height;
    }

   
    public int getArea() {
        return width * height;
    }

   
    public String toString() {
        return "Rectangle(x=" + x + ", y=" + y + ", width=" + width + ", height=" + height + ", area=" + getArea() + ")";
    }
}

class GeometryUtils { // Changed to default access (package-private)
    
    public static Point max_X(ArrayList<Point> pointsArray) {
        if (pointsArray == null || pointsArray.isEmpty()) {
            return null; // Return null if the array is null or empty
        }

        Point maxPoint = pointsArray.get(0); // Assume the first point has the max X initially
        for (Point point : pointsArray) {
            if (point.getX() > maxPoint.getX()) {
                maxPoint = point; // Update if a larger X is found
            }
        }
        return maxPoint;
    }

    public static Point max_Y(ArrayList<Point> pointsArray) {
        if (pointsArray == null || pointsArray.isEmpty()) {
            return null; // Return null if the array is null or empty
        }

        Point maxPoint = pointsArray.get(0); // Assume the first point has the max Y initially
        for (Point point : pointsArray) {
            if (point.getY() > maxPoint.getY()) {
                maxPoint = point; // Update if a larger Y is found
            }
        }
        return maxPoint;
    }

    
    public static Rectangle max_Rect(ArrayList<Rectangle> rectanglesArray) {
        if (rectanglesArray == null || rectanglesArray.isEmpty()) {
            return null; // Return null if the array is null or empty
        }

        Rectangle maxRectangle = rectanglesArray.get(0); // Assume the first rectangle has the max area initially
        int maxAreaValue = maxRectangle.getArea();

        for (Rectangle rect : rectanglesArray) {
            int currentArea = rect.getArea();
            if (currentArea > maxAreaValue) {
                maxAreaValue = currentArea;
                maxRectangle = rect; // Update if a larger area is found
            }
        }

        // Print the details of the rectangle with the biggest area
        System.out.println("\nRectangle with the biggest area:");
        System.out.println("  X: " + maxRectangle.getX());
        System.out.println("  Y: " + maxRectangle.getY());
        System.out.println("  Width: " + maxRectangle.getWidth());
        System.out.println("  Height: " + maxRectangle.getHeight());
        System.out.println("  Area: " + maxAreaValue);
        return maxRectangle;
    }
}

public class Main {
    public static void main(String[] args) {
        Random random = new Random(); // Create a Random object for generating random numbers

        // 1. Create an ArrayList with a total of 20 Point objects
        ArrayList<Point> points = new ArrayList<>();
        System.out.println("Generated Points:");
        for (int i = 0; i < 20; i++) {
            // Generate random x and y values between -10 and 10
            int x = random.nextInt(21) - 10; // (0 to 20) - 10 => -10 to 10
            int y = random.nextInt(21) - 10; // (0 to 20) - 10 => -10 to 10
            Point point = new Point(x, y);
            points.add(point);
            System.out.println("\nNo rectangles generated to find max area.");
        }
        // The max_Rect method already prints the details, so no extra print statement needed here.
    }
}
