import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class Jaikin extends JPanel implements MouseListener, KeyListener {

    private final List<Point> controlPoints = new ArrayList<>();
    private List<Point> smoothPoints = new ArrayList<>();
    private boolean drawCurve = false;
    private int s;
    public Jaikin() {
        setBackground(Color.black);
        addMouseListener(this);
        setFocusable(true); 
        addKeyListener(this);
    }
    private List<Point> chaikinalgo(List<Point> pts) {
        List<Point> out = new ArrayList<>();
        if (pts.size() < 2) return new ArrayList<>(pts);
        out.add(new Point(pts.get(0)));  
        for (int i = 0; i < pts.size() - 1; i++) {
            Point p0 = pts.get(i);
            Point p1 = pts.get(i + 1);
            int qx = (int) Math.round(p0.x + 0.25 * (p1.x - p0.x));
            int qy = (int) Math.round(p0.y + 0.25 * (p1.y - p0.y));
            int rx = (int) Math.round(p0.x + 0.75 * (p1.x - p0.x));
            int ry = (int) Math.round(p0.y + 0.75 * (p1.y - p0.y));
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

    private void generateSevenChaikinStepsAnimated() {
        SwingWorker<Void, List<Point>> worker = new SwingWorker<>() {
            @Override
            protected Void doInBackground() throws Exception {
                List<Point> initials = new ArrayList<>(controlPoints);
                System.out.println(controlPoints);
                List<Point> cur = new ArrayList<>(controlPoints);
                drawCurve = true;
                while (true){
                    if (s == 7){
                        s = 0;
                        cur = initials;
                        continue;
                    }
                    smoothPoints = new ArrayList<>(cur);
                    cur = chaikinalgo(cur);
                    s++;
                    repaint();
                    Thread.sleep(500);
                }
            }
        };
        worker.execute();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.WHITE);
        for (Point p : controlPoints) {
            g.fillOval(p.x - 3, p.y - 3, 4, 4);
        }

        if (drawCurve && controlPoints.size() >= 2) {
              
            g.setColor(Color.RED);
            for (int i = 0; i < smoothPoints.size() - 1; i++) {
                Point p1 = smoothPoints.get(i);
                Point p2 = smoothPoints.get(i + 1);
                g.drawLine(p1.x, p1.y, p2.x, p2.y);
            }
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        controlPoints.add(e.getPoint());
        drawCurve = false;
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ENTER && controlPoints.size() >= 1) {
            generateSevenChaikinStepsAnimated();
        }
    }

    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyReleased(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame f = new JFrame("Jaikin Curve Demo");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(800, 600);
        f.setLocationRelativeTo(null);
        Jaikin panel = new Jaikin();
        f.setContentPane(panel);
        f.setVisible(true);
        panel.requestFocusInWindow(); 
    }
}
