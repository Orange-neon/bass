package bass.geometry;

public class Edge2D {
    public Node2D pt1;
    public Node2D pt2;
    private double m;
    private double x1;
    private double y1;
    private double x2;
    private double y2;
    private boolean isVert = false;
    public Edge2D(Node2D pt1, Node2D pt2) {
        this.pt1 = pt1;
        this.pt2 = pt2;
        x1 = pt1.x;
        x2 = pt2.x;
        y1 = pt1.y;
        y2 = pt2.y;
        if (x1 == x2) {
            isVert = true;
        } else {
            this.m = (y2 - y1) / (x2 - x1);
        }
    }
    public Double evaluate(double x) {
        if (!isVert) {
            return m * (x - x1) + y1;
        }
        //returns NaN only if the line is vertical, does that for every input of x then
        return Double.NaN;
    }
}
