public class ThrowThrowsExample {
    public static void main(String[] args) {
        try {
            throwException();
        } catch (Exception e) {
            System.out.println("Exception caught: " + e);
        }
    }

    public static void throwException() throws Exception {
        throw new Exception("This is an exception");
    }
}
