public class StringIntern {
    public static void main(String[] args) {
        String str = new String("Hello");
        String internedStr = str.intern();

        System.out.println("Original String: " + str);
        System.out.println("Interned String: " + internedStr);
    }
}
