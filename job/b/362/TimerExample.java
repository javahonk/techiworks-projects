import java.util.Timer;
import java.util.TimerTask;

public class TimerExample {
    public static void main(String[] args) {
        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                System.out.println("Task executed");
            }
        };

        timer.schedule(task, 2000); // Schedule task to run after 2000 milliseconds (2 seconds)
        System.out.println("Task scheduled");
    }
}
