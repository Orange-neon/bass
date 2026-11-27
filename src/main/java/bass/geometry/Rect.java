package bass.geometry;

import bass.mapping.Obstacle;

import java.util.ArrayList;
import java.util.List;

public abstract class Rect {
    public Node2D lowerLeftCorner;
    public Node2D upperRightCorner;
    public double width;
    public double height;
    public Node2D[] corners = new Node2D[4];
    public List<Edge2D> edges = new ArrayList<>();
    public Rect(Node2D corner, double width, double height) {
        lowerLeftCorner = corner;
        this.width = width;
        this.height = height;
        upperRightCorner = new Node2D(corner.x + width, corner.y + height);
        corners[0] = new Node2D(corner.x, corner.y);
        corners[1] = new Node2D(corner.x + width, corner.y);
        corners[2] = new Node2D(corner.x, corner.y + height);
        corners[3] = new Node2D(corner.x + width, corner.y + height);
        edges.add(new Edge2D(corners[0], corners[1]));
        edges.add(new Edge2D(corners[0], corners[2]));
        edges.add(new Edge2D(corners[1], corners[3]));
        edges.add(new Edge2D(corners[2], corners[3]));
    }

    public abstract boolean equals(Obstacle other);
}
