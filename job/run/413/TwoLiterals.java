class Shop {
    static String name = "Java Honk";
}

public class TwoLiterals {
    public static void main(String[] args) {
        String s1 = "Java Honk";
        String s2 = "Java Honk";
        System.out.println(s1 == s2);
        System.out.println(s1 == Shop.name);
    }
}
