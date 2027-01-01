public class FinallyWithoutCatchExample {
    public static void main(String[] args) {
        try {
            int data = 100 / 0; // This will cause ArithmeticException
        } finally {
            System.out.println("Finally block executed.");
        }
    }
}
