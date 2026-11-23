package bass.geometry;
public class Point2D {
    public double x;
    public double y;
    public Point2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distTo(Point2D pt) {
        return Math.hypot(pt.x-x, pt.y-y);
    }
}