public class RethrowExceptionExample {
    public static void main(String[] args) {
        try {
            try {
                int data = 100 / 0; // This will cause ArithmeticException
            } catch (ArithmeticException e) {
                System.out.println("Caught in inner catch: " + e);
                throw e; // Re-throwing the exception
            }
        } catch (ArithmeticException e) {
            System.out.println("Caught in outer catch: " + e);
        }
    }
}
