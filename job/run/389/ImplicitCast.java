public class ImplicitCast {
    public static void main(String[] args) {
        int items = 10;
        double price = items;            // no cast needed
        System.out.println(price);

        long exact = 123_456_789L;
        float rounded = exact;           // no cast needed either
        System.out.println(exact + " became " + (long) rounded);
    }
}
