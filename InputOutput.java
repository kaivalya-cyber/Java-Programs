import java.util.Scanner;

public class InputOutputExample {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter an integer: ");
        int integerValue = scanner.nextInt();

        
        scanner.nextLine(); 

        
        System.out.print("Enter a float: ");
        float floatValue = scanner.nextFloat();

        
        scanner.nextLine(); 

        
        System.out.print("Enter a string: ");
        String stringValue = scanner.nextLine();

        
        System.out.println("You entered:");
        System.out.println("Integer: " + integerValue);
        System.out.println("Float: " + floatValue);
        System.out.println("String: " + stringValue);

        
            }
}
