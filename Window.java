import java.awt.Frame;
import java.awt.Toolkit;
import java.awt.Dimension;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.KeyEvent;

public class Window extends Frame implements KeyListener {
    public Window() {
        setTitle("Jaikin");
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(screenSize.width, screenSize.height);
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                if (e.getButton() == MouseEvent.BUTTON1) {
                    System.out.println("left mouse button pressed");
                } else if (e.getButton() == MouseEvent.BUTTON3) {
                    System.out.println("left mouse button2 pressed");
                }
            }
        });

        addKeyListener(this);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        if (code == KeyEvent.VK_ENTER) {
            System.out.println("Enter pressed");
        } else if (code == KeyEvent.VK_ESCAPE) {
            System.out.println("Escape pressed");
        } else if (code == KeyEvent.VK_C) {
            System.out.println("C pressed");
        }
    }

    public void keyReleased(KeyEvent e) {
    }

    public void keyTyped(KeyEvent e) {
    }
}
