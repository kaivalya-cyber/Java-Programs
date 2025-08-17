public class Calculator {
    static double PI = 3.14; // Static variable

    public static double area(double radius) { // Static method
        return PI * radius * radius;
    }

    public static void main(String[] args) {
        System.out.println(Calculator.PI);
        System.out.println(Calculator.area(2.0));
        System.out.println("boo!") + 7
    }
}


