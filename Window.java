import java.awt.Frame;
import java.awt.Toolkit;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.awt.event.KeyEvent;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.image.BufferedImage;

public class Window extends Frame implements KeyListener {
    private PointManager pointManager;
    private AnimationController animationController;
    private BufferedImage buffer;

    public Window() {
        setTitle("Jaikin");
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(screenSize.width, screenSize.height);
        setBackground(Color.BLACK);
        setVisible(true);

        pointManager = new PointManager();
        animationController = new AnimationController(pointManager);
        animationController.setWindow(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                if (e.getButton() == MouseEvent.BUTTON1 && !animationController.isAnimating()) {
                    Point newPoint = new Point(e.getX(), e.getY());
                    pointManager.addPoint(newPoint);
                    repaint();
                    System.out.println("Point added at: " + newPoint);
                }
            }
        });

        addKeyListener(this);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        if (code == KeyEvent.VK_ENTER  && !animationController.isAnimating()) {
            if (pointManager.getPoints().size() > 1) {
                animationController.startAnimation();
                System.out.println("Animation started");
                repaint();
            } else {
                System.out.println("No points to animate. Please add points first.");
            }
        } else if (code == KeyEvent.VK_ESCAPE) {
            System.out.println("Esc pressed: exiting...");
            System.exit(0);
        } else if (code == KeyEvent.VK_C) {
            System.out.println("C pressed: clearing window");
            animationController.stopAnimation();
            pointManager.clear();
            repaint();
        }
    }

    public void keyReleased(KeyEvent e) {
    }

    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void update(Graphics g) {
        if (buffer == null || buffer.getWidth() != getWidth() || buffer.getHeight() != getHeight()) {
            buffer = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_RGB);
        }
        
        Graphics bufferGraphics = buffer.getGraphics();
        paint(bufferGraphics);
        bufferGraphics.dispose();
        
        g.drawImage(buffer, 0, 0, this);
    }

    @Override
    public void paint(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());
        
        g.setColor(Color.WHITE);
        
        if (this.animationController.isAnimating()) {
            for (Point point : pointManager.getOriginalPoints()) {
                g.drawOval(point.x - 5, point.y - 5, 10, 10);
            }
            ArrayList<Point> points = pointManager.getPoints();
            if (points.size() > 1) {
                for (int i = 1; i < points.size(); i++) {
                    Point prev = points.get(i - 1);
                    Point current = points.get(i);
                    g.drawLine(prev.x, prev.y, current.x, current.y);
                }
            }
        } else {
            for (Point point : pointManager.getPoints()) {
                g.drawOval(point.x - 5, point.y - 5, 10, 10);
            }
        }
    }
}
