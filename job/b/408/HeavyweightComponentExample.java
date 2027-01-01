import java.awt.*;

public class HeavyweightComponentExample {
    public static void main(String[] args) {
        Frame frame = new Frame("Heavyweight Component Example");
        Button button = new Button("Click Me"); // Button is a heavyweight component
        frame.add(button);
        frame.setSize(300, 200);
        frame.setVisible(true);
    }
}
