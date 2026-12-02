package bass.mapping;

import bass.config.Configuration;
import bass.geometry.Node2D;
import bass.geometry.Rect;

public class Bounds extends Rect {

    public Bounds(Node2D corner, double width, double height) {
        super(new Node2D(corner.x, corner.y), width, height);
    }

    @Override
    public boolean equals(Obstacle other) {
        return other.upperRightCorner == this.upperRightCorner && other.lowerLeftCorner == this.lowerLeftCorner;
    }
}
