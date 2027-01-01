public class NumericPromotionExample {
    public static void main(String[] args) {
        byte b = 10;
        char c = 'A'; // ASCII value 65
        int result = b + c; // byte and char are promoted to int
        System.out.println("Result: " + result); // Output: 75
    }
}
