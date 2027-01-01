public class StringComparison {
    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "World";
        boolean isEqual = str1.equals(str2);
        int comparison = str1.compareTo(str2);

        System.out.println("Equals: " + isEqual);
        System.out.println("Comparison: " + comparison);
    }
}
