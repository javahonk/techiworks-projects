public class StringToByteArray {
    public static void main(String[] args) {
        String str = "Hello";
        byte[] byteArray = str.getBytes();
        String newStr = new String(byteArray);

        System.out.println("Byte Array: " + java.util.Arrays.toString(byteArray));
        System.out.println("New String: " + newStr);
    }
}
