public class SystemAndApplicationExceptionExample {
    public static void main(String[] args) {
        // System exception (unchecked)
        try {
            int[] array = new int[5];
            int data = array[10]; // ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("System exception caught: " + e);
        }

        // Application exception (checked)
        try {
            throw new Exception("Application exception");
        } catch (Exception e) {
            System.out.println("Application exception caught: " + e);
        }
    }
}
