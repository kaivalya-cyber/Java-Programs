public class MissingReturnError {
    public static int myIntMethod() {
        System.out.println("This method is supposed to return an int.");
        
    }

    public static void main(String[] args) {
        int result = myIntMethod();
        System.out.println("Result: " + result);
    }
}
