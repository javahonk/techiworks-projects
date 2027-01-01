public class InfiniteLoopExample {
    public static void main(String[] args) {
        for (;;) {
            System.out.println("This is an infinite loop");
            // Add a break condition to avoid infinite loop in practice
            break;
        }
    }
}
