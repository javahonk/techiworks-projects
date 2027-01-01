public class FixedProgram {
    public static void main(String[] args) {
        try {
            int data = 100 / 0; // This will cause ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException caught: " + e);
        }
    }
}
