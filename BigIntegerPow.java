// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This program uses a driver program to calculate huge exponents.

import java.math.BigInteger;


public class BigIntegerPow {

  
    public static BigInteger pow(int x, int n) {
        // Handle negative exponents, as the problem implies positive integer exponents.
        if (n < 0) {
            throw new IllegalArgumentException("Exponent must be non-negative.");
        }

        // Base case: x^0 is 1
        if (n == 0) {
            return BigInteger.ONE;
        }

        // Recursively find x to the n/2
        // This significantly reduces the number of multiplications
        BigInteger t = pow(x, n / 2);

        // If n is even, the result is t squared (x^(n/2) * x^(n/2))
        if (n % 2 == 0) {
            // Use BigInteger.multiply for multiplication
            return t.multiply(t);
        } else {
            // If n is odd, the result is t squared times x (x^(n/2) * x^(n/2) * x)
            // Convert 'x' to BigInteger before multiplying
            return t.multiply(t).multiply(BigInteger.valueOf(x));
        }
    }

    
    public static void main(String[] args) {
        System.out.println("Testing BigIntegerPow method:");

        // Test case 1: 2^0 should be 1
        BigInteger result0 = pow(2, 0);
        System.out.println("2^0 = " + result0); // Expected: 1

        // Test case 2: 2^10 should be 1024
        BigInteger result10 = pow(2, 10);
        System.out.println("2^10 = " + result10); // Expected: 1024

        // Test case 3: 2^100 (a large number)
        // This will demonstrate the necessity of BigInteger
        BigInteger result100 = pow(2, 100);
        System.out.println("2^100 = " + result100);
        System.out.println("Number of digits for 2^100: " + result100.toString().length());

        // Test case 4: A different base, e.g., 3^50
        BigInteger result3_50 = pow(3, 50);
        System.out.println("3^50 = " + result3_50);
        System.out.println("Number of digits for 3^50: " + result3_50.toString().length());

        // Example of handling negative exponent (will throw IllegalArgumentException)
        try {
            BigInteger negativeExponentResult = pow(2, -5);
            System.out.println("2^-5 = " + negativeExponentResult); // This line won't be reached
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error for negative exponent: " + e.getMessage());
        }
    }
}
