public class ExceptionHandlingExample {
    public static void main(String[] args) {
        try {
            int data = 100 / 0; // This will cause ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("Exception caught: " + e);
        } finally {
            System.out.println("Finally block executed.");
        }
    }
}
