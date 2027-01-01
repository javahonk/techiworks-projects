public class Utility {
    // Static method for calculating square of a number
    public static int square(int number) {
        return number * number;
    }

    public static void main(String[] args) {
        int result = Utility.square(5);
        System.out.println("Square of 5: " + result);
    }
}
