public class RepairedProgram {
    static void share(int total, int people) {
        if (people == 0) {
            System.out.println("nobody there, nothing to share");
            return;
        }
        System.out.println(total / people + " for each");
    }

    public static void main(String[] args) {
        share(100, 0);
        share(100, 4);
    }
}
