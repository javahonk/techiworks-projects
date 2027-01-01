public class StringVsStringBuffer {
    public static void main(String[] args) {
        String str = "Hello";
        StringBuffer sb = new StringBuffer("Hello");
        sb.append(" World");

        System.out.println("String: " + str);
        System.out.println("StringBuffer: " + sb.toString());
    }
}
