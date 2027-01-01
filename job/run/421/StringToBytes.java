import java.nio.charset.StandardCharsets;

public class StringToBytes {
    public static void main(String[] args) {
        String text = "Grüße";
        byte[] bytes = text.getBytes(StandardCharsets.UTF_8);
        System.out.println(text.length() + " characters, " + bytes.length + " bytes");

        String back = new String(bytes, StandardCharsets.UTF_8);
        String wrong = new String(bytes, StandardCharsets.ISO_8859_1);
        System.out.println("UTF-8:      " + back.equals(text) + ", " + back.length() + " characters");
        System.out.println("ISO-8859-1: " + wrong.equals(text) + ", " + wrong.length() + " characters");
    }
}
