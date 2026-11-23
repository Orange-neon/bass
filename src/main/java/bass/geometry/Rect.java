package bass.geometry;

public class Rect {
    public Node2D lowerLeftCorner;
    public double width;
    public double height;
    public Node2D[] corners = new Node2D[4];;
    public Rect(Node2D corner, double width, double height) {
        lowerLeftCorner = corner;
        this.width = width;
        this.height = height;
        corners[0] = new Node2D(corner.x, corner.y);
        corners[1] = new Node2D(corner.x + width, corner.y);
        corners[2] = new Node2D(corner.x, corner.y + height);
        corners[3] = new Node2D(corner.x + width, corner.y + height);
    }
}
