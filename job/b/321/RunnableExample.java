// Using Runnable interface
public class RunnableExample implements Runnable {
    @Override
    public void run() {
        System.out.println("Runnable running");
    }

    public static void main(String[] args) {
        Thread thread = new Thread(new RunnableExample());
        thread.start();
    }
}

// Using Thread class
class ThreadExample extends Thread {
    @Override
    public void run() {
        System.out.println("Thread running");
    }

    public static void main(String[] args) {
        ThreadExample thread = new ThreadExample();
        thread.start();
    }
}
