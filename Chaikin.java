
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class Jaikin extends JPanel implements MouseListener, MouseMotionListener, KeyListener {

    private final List<Point> points = new ArrayList<>();
    private List<Point> smoothPoints = new ArrayList<>();
    private boolean running = false;
    private int step = 0;
    private Point draggedPoint = null;
    private SwingWorker<Void, List<Point>> worker = null;

    public Jaikin() {
        setBackground(Color.BLACK);
        addMouseListener(this);
        addMouseMotionListener(this);
        setFocusable(true);
        addKeyListener(this);
    }

    private List<Point> jaikinStep(List<Point> pts) {
        if (pts.size() < 2) {
            return new ArrayList<>(pts);
        }
        List<Point> out = new ArrayList<>();
        out.add(new Point(pts.get(0)));
        for (int i = 0; i < pts.size() - 1; i++) {
            Point p0 = pts.get(i);
            Point p1 = pts.get(i + 1);
            int qx = (int) Math.round(0.75 * p0.x + 0.25 * p1.x);
            int qy = (int) Math.round(0.75 * p0.y + 0.25 * p1.y);
            int rx = (int) Math.round(0.25 * p0.x + 0.75 * p1.x);
            int ry = (int) Math.round(0.25 * p0.y + 0.75 * p1.y);
            if (i != 0) {
                out.add(new Point(qx, qy));
            }
            if (i != pts.size() - 2) {
                out.add(new Point(rx, ry));
            }
        }
        out.add(new Point(pts.get(pts.size() - 1)));
        return out;
    }

    private void startAnimation() {
        if (running || points.size() < 2) {
            return;
        }
        running = true;
        step = 0;

        worker = new SwingWorker<>() {
            @Override
            protected Void doInBackground() throws Exception {
                List<Point> cur = new ArrayList<>(points);
                List<Point> initial = new ArrayList<>(points);
                while (!isCancelled()) {
                    smoothPoints = new ArrayList<>(cur);
                    repaint();
                    Thread.sleep(500);
                    cur = jaikinStep(cur);
                    step++;
                    if (step >= 7) {
                        step = 0;
                        cur = new ArrayList<>(initial);
                    }
                }
                return null;
            }
        };
        worker.execute();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.GREEN);
        for (Point p : points) {
            g.fillOval(p.x - 5, p.y - 5, 10, 10);
        }

        if (smoothPoints.size() >= 2) {
            g.setColor(Color.GREEN);
            Graphics2D g2 = (Graphics2D) g;
            g2.setStroke(new BasicStroke(3));
            for (int i = 0; i < smoothPoints.size() - 1; i++) {
                Point p1 = smoothPoints.get(i);
                Point p2 = smoothPoints.get(i + 1);
                g2.drawLine(p1.x, p1.y, p2.x, p2.y);
            }
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (!running) {
            points.add(e.getPoint());
            repaint();
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        for (Point p : points) {
            if (p.distance(e.getPoint()) < 10) {
                draggedPoint = p;
                break;
            }
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        draggedPoint = null;
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (draggedPoint != null) {
            draggedPoint.setLocation(e.getPoint());
            repaint();
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    @Override
    public void mouseMoved(MouseEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            startAnimation();
        } else if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            System.exit(0);
        } else if (e.getKeyCode() == KeyEvent.VK_C && running) {
            if (worker != null && !worker.isDone()) {
                worker.cancel(true);
            }
            running = false;
            points.clear();
            smoothPoints.clear();
            repaint();
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Jaikin Curve");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);
        Jaikin panel = new Jaikin();
        frame.setContentPane(panel);
        frame.setVisible(true);
        panel.requestFocusInWindow();
    }
}