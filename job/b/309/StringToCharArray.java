public class StringToCharArray {
    public static void main(String[] args) {
        String str = "Hello";
        char[] charArray = str.toCharArray();
        String newStr = new String(charArray);

        System.out.println("Char Array: " + java.util.Arrays.toString(charArray));
        System.out.println("New String: " + newStr);
    }
}
