import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class Chaikin extends JPanel implements KeyListener, MouseListener {
    private final List<Point> points = new ArrayList<>();
    private final List<List<Point>> steps = new ArrayList<>();
    private int step = 0;
    private boolean running = false;

    public Chaikin() {
        setBackground(Color.BLACK);
        addMouseListener(this);
        setFocusable(true);
        addKeyListener(this);
    }

    private List<Point> chaikin(List<Point> pts) {
        List<Point> res = new ArrayList<>();
        for (int i = 0; i < pts.size() - 1; i++) {
            Point p = pts.get(i), q = pts.get(i + 1);
            int x1 = (int) (0.75 * p.x + 0.25 * q.x);
            int y1 = (int) (0.75 * p.y + 0.25 * q.y);
            int x2 = (int) (0.25 * p.x + 0.75 * q.x);
            int y2 = (int) (0.25 * p.y + 0.75 * q.y);
            res.add(new Point(x1, y1));
            res.add(new Point(x2, y2));
        }
        return res;
    }

    private void buildSteps() {
        steps.clear();
        List<Point> cur = new ArrayList<>(points);
        steps.add(cur);
        for (int i = 0; i < 7; i++) {
            cur = chaikin(cur);
            steps.add(cur);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.GREEN);
        if (points.isEmpty()) return;
        if (points.size() == 1) {
            Point p = points.get(0);
            g.fillOval(p.x - 5, p.y - 5, 10, 10);
            return;
        }
        if (points.size() == 2) {
            g.drawLine(points.get(0).x, points.get(0).y, points.get(1).x, points.get(1).y);
            return;
        }
        List<Point> cur = steps.get(step);
        for (int i = 0; i < cur.size() - 1; i++) {
            Point p = cur.get(i), q = cur.get(i + 1);
            g.drawLine(p.x, p.y, q.x, q.y);
        }
        for (Point p : points)  g.fillOval(p.x - 5, p.y - 5, 10, 10);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) System.exit(0);
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            if (points.size() >= 3) {
                buildSteps();
                running = true;
                new Timer(800, ev -> {
                    if (!running) return;
                    step = (step + 1) % steps.size();
                    repaint();
                }).start();
            }
        }
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
    @Override public void mouseClicked(MouseEvent e) {
        if (!running) {
            points.add(e.getPoint());
            repaint();
        }
    }
    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}

    public static void main(String[] args) {
        JFrame f = new JFrame("Chaikin");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(800, 600);
        f.add(new Chaikin());
        f.setVisible(true);
    }
}
