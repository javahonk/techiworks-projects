public class ProblematicProgram {
    public static void main(String[] args) {
        try {
            int data = 100 / 0; // This will cause ArithmeticException
        } catch (Exception e) {
            System.out.println("Exception caught: " + e);
        }
    }
}
