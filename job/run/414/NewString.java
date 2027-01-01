public class NewString {
    public static void main(String[] args) {
        String s = new String("Java Honk");
        System.out.println("same object as the literal: " + (s == "Java Honk"));
        System.out.println("same text:                  " + s.equals("Java Honk"));
    }
}
