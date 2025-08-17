import java.awt.Point;
import java.awt.Rectangle;
import java.util.Random;

// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This Java program generates arrays of random Point and Rectangle objects, then identifies and reports the point with the maximum X and Y coordinates and the rectangle with the largest area.
public class GeometryOperations {

    // 2. Method to find the Point with the biggest X value
    public static Point maxX(Point[] points) {
        if (points == null || points.length == 0) {
            return null; // Handle empty or null array
        }
        Point maxPoint = points[0];
        for (int i = 1; i < points.length; i++) {
            if (points[i].x > maxPoint.x) {
                maxPoint = points[i];
            }
        }
        return maxPoint;
    }

    // 2. Method to find the Point with the biggest Y value
    public static Point maxY(Point[] points) {
        if (points == null || points.length == 0) {
            return null; // Handle empty or null array
        }
        Point maxPoint = points[0];
        for (int i = 1; i < points.length; i++) {
            if (points[i].y > maxPoint.y) {
                maxPoint = points[i];
            }
        }
        return maxPoint;
    }

    // 4. Method to find the Rectangle with the biggest area
    public static Rectangle maxRect(Rectangle[] rectangles) {
        if (rectangles == null || rectangles.length == 0) {
            return null; // Handle empty or null array
        }
        Rectangle maxAreaRect = rectangles[0];
        long maxArea = (long) maxAreaRect.width * maxAreaRect.height; // Use long for area to prevent overflow

        for (int i = 1; i < rectangles.length; i++) {
            long currentArea = (long) rectangles[i].width * rectangles[i].height;
            if (currentArea > maxArea) {
                maxArea = currentArea;
                maxAreaRect = rectangles[i];
            }
        }
        System.out.println("Rectangle with the biggest area:");
        System.out.println("X: " + maxAreaRect.x + ", Y: " + maxAreaRect.y +
                           ", Width: " + maxAreaRect.width + ", Height: " + maxAreaRect.height);
        return maxAreaRect;
    }

    public static void main(String[] args) {
        Random rand = new Random();

        // 1. Create an array of 20 Point objects
        Point[] points = new Point[20];
        System.out.println("--- 20 Random Points ---");
        for (int i = 0; i < points.length; i++) {
            int x = rand.nextInt(21) - 10; // Random x between -10 and 10
            int y = rand.nextInt(21) - 10; // Random y between -10 and 10
            points[i] = new Point(x, y);
            System.out.println("Point " + (i + 1) + ": (" + points[i].x + ", " + points[i].y + ")");
        }
        System.out.println();

        // 2. Call max_X and max_Y methods
        Point pointWithMaxX = maxX(points);
        if (pointWithMaxX != null) {
            System.out.println("Point with biggest X value: (" + pointWithMaxX.x + ", " + pointWithMaxX.y + ")");
        }

        Point pointWithMaxY = maxY(points);
        if (pointWithMaxY != null) {
            System.out.println("Point with biggest Y value: (" + pointWithMaxY.y + ", " + pointWithMaxY.y + ")");
        }
        System.out.println();

        // 3. Create an array of 20 Rectangle objects
        Rectangle[] rectangles = new Rectangle[20];
        System.out.println("--- 20 Random Rectangles ---");
        for (int i = 0; i < rectangles.length; i++) {
            int x = rand.nextInt(21) - 10; // Random x between -10 and 10
            int y = rand.nextInt(21) - 10; // Random y between -10 and 10
            int width = rand.nextInt(91) + 10; // Random width between 10 and 100
            int height = rand.nextInt(91) + 10; // Random height between 10 and 100
            rectangles[i] = new Rectangle(x, y, width, height);
            System.out.println("Rectangle " + (i + 1) + ": (x=" + rectangles[i].x + ", y=" + rectangles[i].y +
                               ", width=" + rectangles[i].width + ", height=" + rectangles[i].height +
                               ", area=" + ((long)rectangles[i].width * rectangles[i].height) + ")");
        }
        System.out.println();

        // 4. Call max_Rect method
        Rectangle biggestRectangle = maxRect(rectangles);
        System.out.println();
    }
}
