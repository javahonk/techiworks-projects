public class EmptyArrayExample {
    public static void main(String[] args) {
        int[] array = new int[0]; // Empty array

        if (array != null && array.length == 0) {
            System.out.println("The array is not null but empty.");
        }
    }
}
