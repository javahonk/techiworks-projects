public class StringToNumber {
    public static void main(String[] args) {
        String numberStr = "123";
        int number = Integer.parseInt(numberStr);
        double doubleNumber = Double.parseDouble(numberStr);

        System.out.println("Integer: " + number);
        System.out.println("Double: " + doubleNumber);
    }
}
