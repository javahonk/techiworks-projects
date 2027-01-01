public class ExplicitCast {
    public static void main(String[] args) {
        System.out.println((int) 9.99);            // decimals are cut off
        System.out.println((byte) 200);            // does not fit, turns negative
        System.out.println((int) 3_000_000_000.0); // stops at the largest int

        Object o = "bell";
        String s = (String) o;                     // you know more than the compiler
        System.out.println(s.length());
    }
}
