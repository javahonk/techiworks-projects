public class PrecedenceAssociativityExample {
    public static void main(String[] args) {
        int result = 2 + 3 * 4; // Multiplication has higher precedence than addition
        System.out.println("Result: " + result); // Output: 14

        int x = 10;
        int y = 5;
        int z = x - y - 2; // Left-to-right associativity for subtraction
        System.out.println("Result: " + z); // Output: 3
    }
}
