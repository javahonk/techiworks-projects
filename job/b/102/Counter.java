public class Counter {
    // Static variable to keep track of the number of instances
    static int count = 0;

    public Counter() {
        count++;
    }

    public static void main(String[] args) {
        new Counter();
        new Counter();
        new Counter();
        System.out.println("Total objects created: " + Counter.count); // Output: 3
    }
}
