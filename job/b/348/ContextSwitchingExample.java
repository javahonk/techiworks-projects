public class ContextSwitchingExample extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName() + " is running");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        ContextSwitchingExample t1 = new ContextSwitchingExample();
        ContextSwitchingExample t2 = new ContextSwitchingExample();

        t1.start();
        t2.start();
    }
}
