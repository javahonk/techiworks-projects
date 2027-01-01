public class MultithreadingExample {
    public static void main(String[] args) {
        // Using Runnable interface
        Runnable task1 = () -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Runnable Thread: " + i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        // Using Thread class
        Thread task2 = new Thread() {
            @Override
            public void run() {
                for (int i = 0; i < 5; i++) {
                    System.out.println("Thread Class: " + i);
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        };

        Thread t1 = new Thread(task1);
        t1.start();
        task2.start();
    }
}
