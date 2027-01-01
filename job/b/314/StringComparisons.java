public class StringComparisons {
    public static void main(String[] args) {
        String str = "Hello";
        StringBuffer sbf = new StringBuffer("Hello");
        StringBuilder sbd = new StringBuilder("Hello");

        str = str.concat(" World");
        sbf.append(" World");
        sbd.append(" World");

        System.out.println("String: " + str);
        System.out.println("StringBuffer: " + sbf.toString());
        System.out.println("StringBuilder: " + sbd.toString());
    }
}
