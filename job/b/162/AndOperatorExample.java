public class AndOperatorExample {
    public static void main(String[] args) {
        // Bitwise AND
        int a = 5; // 0101 in binary
        int b = 3; // 0011 in binary
        int result = a & b; // 0001 in binary (1 in decimal)
        System.out.println("Bitwise AND result: " + result);

        // Logical AND
        boolean x = true;
        boolean y = false;
        boolean logicalResult = x && y; // false
        System.out.println("Logical AND result: " + logicalResult);
    }
}
