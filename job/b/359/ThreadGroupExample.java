public class ThreadGroupExample {
    public static void main(String[] args) {
        ThreadGroup group = new ThreadGroup("Group 1");

        Thread t1 = new Thread(group, () -> {
            System.out.println("Thread 1 running");
        });

        Thread t2 = new Thread(group, () -> {
            System.out.println("Thread 2 running");
        });

        t1.start();
        t2.start();

        System.out.println("Active threads in group: " + group.activeCount());
    }
}
