package bass.geometry;
public class Node2D {
    public double x;
    public double y;
    public Node2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distTo(Node2D pt) {
        return Math.hypot(pt.x-x, pt.y-y);
    }
}