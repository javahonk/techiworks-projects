public class EmptyCatchBlockExample {
    public static void main(String[] args) {
        try {
            int data = 100 / 0; // This will cause ArithmeticException
        } catch (ArithmeticException e) {
            // Empty catch block
        }
        System.out.println("Program continues...");
    }
}
