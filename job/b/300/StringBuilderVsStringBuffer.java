public class StringBuilderVsStringBuffer {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");

        System.out.println("StringBuilder: " + sb.toString());
    }
}
