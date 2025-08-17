import java.util.Scanner; 


public class FocalLengthCalculator {

   
    public static double reciprocal(double x) {
        // Check for division by zero to prevent runtime errors, though for this specific
        // problem, distances are expected to be positive.
        if (x == 0) {
            System.out.println("Warning: Attempted to calculate reciprocal of zero. Returning 0.0.");
            return 0.0;
        }
        return 1.0 / x;
    }

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance from object to lens in meters: ");
        double do_meters = input.nextDouble(); // Read distance to object in meters

        System.out.print("Enter distance from lens to image sensor in cm: ");
        double di_cm = input.nextDouble();   // Read distance to image sensor in centimeters

        // Convert distances to millimeters (mm)
        // 1 meter = 1000 millimeters
        // 1 centimeter = 10 millimeters
        double do_mm = do_meters * 1000; // Object distance in millimeters
        double di_mm = di_cm * 10;       // Image sensor distance in millimeters

        // Calculate 1/f using the reciprocal method
        // 1/f = 1/do + 1/di
        double reciprocal_f = reciprocal(do_mm) + reciprocal(di_mm);

        // Calculate f (focal length) by taking the reciprocal of 1/f
        double focalLength_mm = reciprocal(reciprocal_f);

        // Display the calculated focal length, formatted to two decimal places
        System.out.printf("The focal length is %.2f mm.\n", focalLength_mm);
    }
}
