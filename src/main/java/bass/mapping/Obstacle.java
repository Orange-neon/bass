package bass.mapping;

import bass.config.Configuration;
import bass.geometry.Node2D;
import bass.geometry.Rect;

public class Obstacle extends Rect {

    public Obstacle(Node2D corner, double width, double height) {
        super(
                new Node2D(
                        corner.x - Configuration.effectiveRobotRadius,
                        corner.y - Configuration.effectiveRobotRadius
                ),
                width + 2 * Configuration.effectiveRobotRadius,
                height + 2 * Configuration.effectiveRobotRadius
        );
    }

    @Override
    public boolean equals(Obstacle other) {
        return other.upperRightCorner == this.upperRightCorner && other.lowerLeftCorner == this.lowerLeftCorner;
    }
}
