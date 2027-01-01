public class ThrowableExample {
    public static void main(String[] args) {
        try {
            throw new Exception("This is an exception");
        } catch (Exception e) {
            System.out.println("Caught Exception: " + e);
        }

        try {
            throw new Error("This is an error");
        } catch (Error e) {
            System.out.println("Caught Error: " + e);
        }
    }
}
