public class ThreadDumpExample {
    public static void main(String[] args) {
        Runnable task = () -> {
            while (true) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        // Simulate waiting for some time before taking a thread dump
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Trigger thread dump manually (in a real application, this would be done using external tools)
        Thread.getAllStackTraces().forEach((thread, stackTrace) -> {
            System.out.println("Thread: " + thread.getName());
            for (StackTraceElement element : stackTrace) {
                System.out.println("\tat " + element);
            }
        });
    }
}
