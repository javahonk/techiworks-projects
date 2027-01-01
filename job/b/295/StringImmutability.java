public class StringImmutability {
    public static void main(String[] args) {
        String str = "Hello";
        String newStr = str.concat(" World");

        System.out.println("Original String: " + str); // Hello
        System.out.println("Modified String: " + newStr); // Hello World
    }
}
