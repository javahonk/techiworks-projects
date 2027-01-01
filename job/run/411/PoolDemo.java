public class PoolDemo {
    public static void main(String[] args) {
        String a = "bell", b = "bell";
        String half = "be";
        String c = half + "ll";          // made at run time
        System.out.println("two literals:    " + (a == b));
        System.out.println("made at runtime: " + (a == c));
        System.out.println("after intern():  " + (a == c.intern()));
    }
}
