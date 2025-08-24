import java.util.ArrayList;
import java.awt.Point;

public class PointManager {
    private ArrayList<Point> controlPoints;

    public PointManager() {
        controlPoints = new ArrayList<>();
    }

    public void addPoint(Point point){
        controlPoints.add(point);
    }

    public void replacePoints(ArrayList<Point> points){
        this.controlPoints = points;
    }

    public ArrayList<Point> getPoints() {
        return controlPoints;
    }
}
