public class ShiftOperatorsExample {
    public static void main(String[] args) {
        int signedShift = -8 >> 2; // Signed right shift
        int unsignedShift = -8 >>> 2; // Unsigned right shift

        System.out.println("Signed right shift: " + signedShift); // Output: -2
        System.out.println("Unsigned right shift: " + unsignedShift); // Output: 1073741822
    }
}
