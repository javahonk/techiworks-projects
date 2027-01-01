public class StringSubSequence {
    public static void main(String[] args) {
        String str = "Hello World";
        CharSequence sub = str.subSequence(0, 5);

        System.out.println("SubSequence: " + sub);
    }
}
