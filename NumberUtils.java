public class NumberUtils {


    public static int max(int a, int b, int c) {
        
        return Math.max(Math.max(a, b), c);

        
    }

    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 25;
        int num3 = 15;

        int largestNumber = max(num1, num2, num3);
        System.out.println("The largest number is: " + largestNumber);  
    }
}


