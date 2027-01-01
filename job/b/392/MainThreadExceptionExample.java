public class MainThreadExceptionExample {
    public static void main(String[] args) {
        String str = null;
        System.out.println(str.length()); // This will cause NullPointerException
    }
}
