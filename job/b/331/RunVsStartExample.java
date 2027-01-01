public class RunVsStartExample extends Thread {
    @Override
    public void run() {
        System.out.println("Thread is running");
    }

    public static void main(String[] args) {
        RunVsStartExample thread = new RunVsStartExample();
        thread.run(); // Calls run method directly
        thread.start(); // Starts a new thread
    }
}
