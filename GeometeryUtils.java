// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This program uses arrays and methods to return the biggest rectangle


import java.util.ArrayList; // Import ArrayList for dynamic arrays

public class GeometryUtils {

   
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
