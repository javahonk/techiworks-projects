public class SizeOf {
    public static void main(String[] args) {
        int sizeof = Integer.BYTES;   // works even as a name, so it is no keyword
        System.out.println("int:  " + sizeof + " bytes");
        System.out.println("long: " + Long.BYTES + " bytes");
    }
}
