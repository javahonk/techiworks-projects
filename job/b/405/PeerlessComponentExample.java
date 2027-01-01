import javax.swing.*;

public class PeerlessComponentExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Peerless Component Example");
        JButton button = new JButton("Click Me"); // JButton is a peerless component
        frame.add(button);
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
