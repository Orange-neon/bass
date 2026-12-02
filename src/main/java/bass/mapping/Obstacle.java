package bass.mapping;

import bass.config.Configuration;
import bass.geometry.Node2D;
import bass.geometry.Rect;

public class Obstacle extends Rect {

    public Obstacle(Node2D corner, double width, double height, double effectiveRobotRadius) {
        super(
                new Node2D(
                        corner.x - effectiveRobotRadius,
                        corner.y - effectiveRobotRadius
                ),
                width + 2 * effectiveRobotRadius,
                height + 2 * effectiveRobotRadius
        );
    }

    @Override
    public boolean equals(Obstacle other) {
        return other.upperRightCorner == this.upperRightCorner && other.lowerLeftCorner == this.lowerLeftCorner;
    }
}
