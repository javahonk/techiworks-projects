public class ArrayExample {
    public static void main(String[] args) {
        // Array of primitive data type
        int[] intArray = {1, 2, 3, 4, 5};

        // Array of objects
        String[] strArray = {"A", "B", "C"};

        System.out.println("Array of ints: ");
        for (int i : intArray) {
            System.out.print(i + " ");
        }

        System.out.println("\nArray of strings: ");
        for (String s : strArray) {
            System.out.print(s + " ");
        }
    }
}
