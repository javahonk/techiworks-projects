public class LoopExample {
    public static void main(String[] args) {
        int count = 0;

        // while loop
        while (count < 1) {
            System.out.println("This is a while loop");
            count++;
        }

        count = 0;

        // do-while loop
        do {
            System.out.println("This is a do-while loop");
            count++;
        } while (count < 1);
    }
}
