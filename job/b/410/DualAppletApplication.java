import java.applet.Applet;
import java.awt.Graphics;

public class DualAppletApplication extends Applet {
    public void paint(Graphics g) {
        g.drawString("Hello, Applet!", 20, 20);
    }

    public static void main(String[] args) {
        System.out.println("Hello, Application!");
    }
}
