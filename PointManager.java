import java.util.ArrayList;
import java.awt.Point;

public class PointManager {
    private ArrayList<Point> controlPoints;
    private ArrayList<Point> originalPoints;

    public ArrayList<Point> getOriginalPoints(){
        return this.originalPoints;
    }

    public void saveOriginalPoints() {
        this.originalPoints = new ArrayList<>();
        for (Point point : this.controlPoints) {
            this.originalPoints.add(new Point(point.x, point.y));
        }
    }

    public void reset(){
        this.controlPoints = new ArrayList<>();
        for (Point point : this.originalPoints) {
            this.controlPoints.add(new Point(point.x, point.y));
        }
    }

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

    public void setPoints(ArrayList<Point> points) {
        this.controlPoints = points; 
    }

    public void clear(){
        this.controlPoints.clear();
    }
}
