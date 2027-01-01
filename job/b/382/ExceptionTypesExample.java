public class ExceptionTypesExample {
    public static void main(String[] args) {
        // Checked exception
        try {
            throw new Exception("Checked exception");
        } catch (Exception e) {
            System.out.println("Caught checked exception: " + e);
        }

        // Unchecked exception
        try {
            throw new RuntimeException("Unchecked exception");
        } catch (RuntimeException e) {
            System.out.println("Caught unchecked exception: " + e);
        }
    }
}
