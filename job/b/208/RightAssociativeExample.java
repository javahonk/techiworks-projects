public class RightAssociativeExample {
    public static void main(String[] args) {
        int a, b;
        a = b = 5; // read as a = (b = 5)
        System.out.println(a + " " + b); // Output: 5 5

        int n = 0;
        String s = n > 0 ? "plus" : n < 0 ? "minus" : "zero";
        System.out.println(s); // Output: zero
    }
}
