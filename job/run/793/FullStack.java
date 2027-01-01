public class FullStack {
    static int depth;
    static void down() { depth++; down(); }

    public static void main(String[] args) {
        int[] onTheHeap = {1, 2, 3};
        try {
            down();
        } catch (StackOverflowError e) {
            System.out.println("stack full, more than 1000 calls deep: " + (depth > 1000));
        }
        System.out.println("the array on the heap is still there: " + onTheHeap.length);
    }
}
