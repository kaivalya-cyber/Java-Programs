public class Overloading { 


public static int evaluate(int a, int b, int c) {
        System.out.println("Evaluate method (3 ints) called.");
        return a + b + c;
    }

    
    public static double evaluate(double d1, double d2, int i) {
        System.out.println("Evaluate method (2 doubles + 1 int) called.");
        return d1 * d2 * i;
    }
}
  
    
    

