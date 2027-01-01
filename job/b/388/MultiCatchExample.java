public class MultiCatchExample {
    public static void main(String[] args) {
        try {
            int[] array = new int[5];
            int data = array[10]; // This will cause ArrayIndexOutOfBoundsException
            int result = 100 / 0; // This will cause ArithmeticException
        } catch (ArrayIndexOutOfBoundsException | ArithmeticException e) {
            System.out.println("Exception caught: " + e);
        }
    }
}
