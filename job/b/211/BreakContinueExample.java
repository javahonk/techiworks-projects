public class BreakContinueExample {
    public static void main(String[] args) {
        // break statement example
        for (int i = 0; i < 5; i++) {
            if (i == 3) {
                break;
            }
            System.out.println("Break loop: " + i);
        }

        // continue statement example
        for (int j = 0; j < 5; j++) {
            if (j == 3) {
                continue;
            }
            System.out.println("Continue loop: " + j);
        }
    }
}
