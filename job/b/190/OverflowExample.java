public class OverflowExample {
    public static void main(String[] args) {
        int max = Integer.MAX_VALUE;
        int min = Integer.MIN_VALUE;

        System.out.println("Max value: " + max);
        System.out.println("Min value: " + min);

        // Overflow
        int overflow = max + 1;
        System.out.println("Overflow result: " + overflow); // Output: -2147483648

        // Underflow
        int underflow = min - 1;
        System.out.println("Underflow result: " + underflow); // Output: 2147483647
    }
}
