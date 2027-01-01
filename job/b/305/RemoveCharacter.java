public class RemoveCharacter {
    public static void main(String[] args) {
        String str = "Hello World";
        char ch = 'o';
        System.out.println("Modified String: " + removeChar(str, ch));
    }

    public static String removeChar(String str, char ch) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != ch) {
                sb.append(str.charAt(i));
            }
        }
        return sb.toString();
    }
}
