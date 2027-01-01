public class IncrementOperatorExample {
    public static void main(String[] args) {
        int a = 5;
        int b = ++a; // Prefix: a is incremented to 6, then b is assigned 6
        System.out.println("Prefix: a = " + a + ", b = " + b); // Output: a = 6, b = 6

        int x = 5;
        int y = x++; // Postfix: y is assigned 5, then x is incremented to 6
        System.out.println("Postfix: x = " + x + ", y = " + y); // Output: x = 6, y = 5
    }
}
