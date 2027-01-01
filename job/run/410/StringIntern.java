public class StringIntern {
    public static void main(String[] args) {
        String literal = "Hello";
        String made = new String("Hello");
        System.out.println("before intern(): " + (made == literal));
        made = made.intern();
        System.out.println("after intern():  " + (made == literal));
    }
}
