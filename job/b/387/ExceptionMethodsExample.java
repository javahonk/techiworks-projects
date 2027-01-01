public class ExceptionMethodsExample {
    public static void main(String[] args) {
        try {
            throw new Exception("This is an exception");
        } catch (Exception e) {
            System.out.println("Message: " + e.getMessage());
            System.out.println("String: " + e.toString());
            System.out.print("Stack Trace: ");
            e.printStackTrace();
        }
    }
}
