public class InstanceofExample {
    public static void main(String[] args) {
        String str = "Hello";
        boolean isString = str instanceof String;
        System.out.println("Is str a String? " + isString); // Output: true

        Integer num = 10;
        boolean isNumber = num instanceof Number;
        System.out.println("Is num a Number? " + isNumber); // Output: true
    }
}
