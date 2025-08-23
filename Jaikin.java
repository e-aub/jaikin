import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class Jaikin extends JPanel {

    private final List<Point> controlPoints = new ArrayList<>();
    public Jaikin() {
        setBackground(Color.black);
    }
    private List<Point> chaikinalgo(List<Point> pts) {
        List<Point> out = new ArrayList<>();
        if (pts.size() < 2) return new ArrayList<>(pts);

        out.add(new Point(pts.get(0))); 

        for (int i = 0; i < pts.size() - 1; i++) {
            Point p0 = pts.get(i);
            Point p1 = pts.get(i + 1);

            int qx = (int) Math.round(0.75 * p0.x + 0.25 * p1.x);
            int qy = (int) Math.round(0.75 * p0.y + 0.25 * p1.y);
            int rx = (int) Math.round(0.25 * p0.x + 0.75 * p1.x);
            int ry = (int) Math.round(0.25 * p0.y + 0.75 * p1.y);

            out.add(new Point(qx, qy));
            out.add(new Point(rx, ry));
        }

        out.add(new Point(pts.get(pts.size() - 1)));
        return out;
    }
    
    private void generateSevenChaikinSteps() {
        List<Point> cur = new ArrayList<>(controlPoints);
        for (int i = 0; i < 7; i++) {
            cur = chaikinalgo(cur);
        }
    }

    public static void main(String[] args) {
            JFrame f = new JFrame("myJaikin");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setSize(800, 600);
            f.setLocationRelativeTo(null);
            f.setContentPane(new Jaikin());
            f.setVisible(true);
    }
}
