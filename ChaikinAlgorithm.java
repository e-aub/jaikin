import java.awt.Point;
import java.util.ArrayList;

public class ChaikinAlgorithm {
    public static void chaikin(PointManager pointManager) {
        ArrayList<Point> points = pointManager.getPoints();
        if (points.size() < 2) return;

        ArrayList<Point> newPoints = new ArrayList<>();

        if (points.size() == 2) {
            newPoints.add(points.get(0));
            newPoints.add(points.get(1));
        } else {
            newPoints.add(points.get(0));
            
            for (int i = 0; i < points.size() - 1; i++) {
                Point p0 = points.get(i);
                Point p1 = points.get(i + 1);

                int qx = (int) (0.75 * p0.x + 0.25 * p1.x);
                int qy = (int) (0.75 * p0.y + 0.25 * p1.y);
                Point q = new Point(qx, qy);

                int rx = (int) (0.25 * p0.x + 0.75 * p1.x);
                int ry = (int) (0.25 * p0.y + 0.75 * p1.y);
                Point r = new Point(rx, ry);

                newPoints.add(q);
                newPoints.add(r);
            }

            newPoints.add(points.get(points.size() - 1));
        }

        pointManager.setPoints(newPoints);
    }
}
