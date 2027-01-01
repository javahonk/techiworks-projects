public class IfSwitchComparison {
    public static void main(String[] args) {
        int number = 2;

        // Using if-else
        if (number == 1) {
            System.out.println("One");
        } else if (number == 2) {
            System.out.println("Two");
        } else {
            System.out.println("Other");
        }

        // Using switch
        switch (number) {
            case 1:
                System.out.println("One");
                break;
            case 2:
                System.out.println("Two");
                break;
            default:
                System.out.println("Other");
        }
    }
}
