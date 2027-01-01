import java.awt.*;
import javax.swing.*;

public class ScrollPaneExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("ScrollPane Example");
        JTextArea textArea = new JTextArea(20, 20);
        JScrollPane scrollPane = new JScrollPane(textArea);

        frame.add(scrollPane);
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
