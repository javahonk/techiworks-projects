public class StartThreadTwiceExample extends Thread {
    @Override
    public void run() {
        System.out.println("Thread is running");
    }

    public static void main(String[] args) {
        StartThreadTwiceExample thread = new StartThreadTwiceExample();
        thread.start();
        try {
            thread.start(); // This will throw an exception
        } catch (IllegalThreadStateException e) {
            System.out.println("Cannot start thread twice");
        }
    }
}
