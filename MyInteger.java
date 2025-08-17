// Name: Kaivalya Singh
// Student ID: 1085058
// Description: This program uses methods to dtermine what types of intgers are numbers
public class MyInteger {
    private int value;
    private static int instanceCount = 0;

    public MyInteger(int value) {
        this.value = value;
        instanceCount++;
    }

    public int getValue() {
        return value;
    }

    public boolean isEven() {
        return value % 2 == 0;
    }

    public boolean isOdd() {
        return value % 2 != 0;
    }

    public boolean isPrime() {
        if (value <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(value); i++) {
            if (value % i == 0) {
                return false;
            }
            
        }
        return true;
    }

    public static boolean isEven(int val) {
        return val % 2 == 0;
    }

    public static boolean isOdd(int val) {
        return val % 2 != 0;
    }

    public static boolean isPrime(int val) {
        if (val <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(val); i++) {
            if (val % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isEven(MyInteger myInt) {
        return myInt.isEven();
    }

    public static boolean isOdd(MyInteger myInt) {
        return myInt.isOdd();
    }

    public static boolean isPrime(MyInteger myInt) {
        return myInt.isPrime();
    }

    public static int getInstanceCount() {
        return instanceCount;
    }

    public boolean equals(int val) {
        return value == val;
    }

    public boolean equals(MyInteger myInt) {
        return value == myInt.getValue();
    }

    public static int parseInt(char[] chars) {
        int result = 0;
        for (int i = 0; i < chars.length; i++) {
            result = result * 10 + Character.getNumericValue(chars[i]);
        }
        return result;
    }

    public static int parseInt(String s) {
        return Integer.parseInt(s);
    }

    public static void main(String[] args) {
        // Test program
        System.out.println("Testing MyInteger Class:");

        MyInteger num1 = new MyInteger(7);
        MyInteger num2 = new MyInteger(10);
        MyInteger num3 = new MyInteger(23);

        System.out.println("\n--- Instance Methods ---");
        System.out.println("num1 (value: " + num1.getValue() + "):");
        System.out.println("  isEven(): " + num1.isEven());
        System.out.println("  isOdd(): " + num1.isOdd());
        System.out.println("  isPrime(): " + num1.isPrime());

        System.out.println("\nnum2 (value: " + num2.getValue() + "):");
        System.out.println("  isEven(): " + num2.isEven());
        System.out.println("  isOdd(): " + num2.isOdd());
        System.out.println("  isPrime(): " + num2.isPrime());

        System.out.println("\n--- Static Methods (int) ---");
        System.out.println("isEven(4): " + MyInteger.isEven(4));
        System.out.println("isOdd(4): " + MyInteger.isOdd(4));
        System.out.println("isPrime(5): " + MyInteger.isPrime(5));
        System.out.println("isPrime(9): " + MyInteger.isPrime(9));

        System.out.println("\n--- Static Methods (MyInteger) ---");
        System.out.println("isEven(num1): " + MyInteger.isEven(num1));
        System.out.println("isOdd(num2): " + MyInteger.isOdd(num2));
        System.out.println("isPrime(num3): " + MyInteger.isPrime(num3));

        System.out.println("\n--- Equality Methods ---");
        System.out.println("num1.equals(7): " + num1.equals(7));
        System.out.println("num1.equals(new MyInteger(7)): " + num1.equals(new MyInteger(7)));
        System.out.println("num2.equals(7): " + num2.equals(7));
        System.out.println("num2.equals(num1): " + num2.equals(num1));


        System.out.println("\n--- parseInt Methods ---");
        char[] charArray = {'1', '2', '3'};
        System.out.println("parseInt({'1','2','3'}): " + MyInteger.parseInt(charArray));
        System.out.println("parseInt(\"456\"): " + MyInteger.parseInt("456"));

        System.out.println("\n--- Instance Count ---");
        System.out.println("Number of MyInteger instances created: " + MyInteger.getInstanceCount());
    }
}
