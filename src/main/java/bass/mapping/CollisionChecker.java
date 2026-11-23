package bass.mapping;

import bass.geometry.Edge2D;
import bass.geometry.Node2D;

public class CollisionChecker {
    public static Edge2D edge;
    public static Obstacle obstacle;

    public static boolean edgeHitsObstacle(Edge2D edge, Obstacle obstacle) {
        boolean edgeAbove = false;
        boolean edgeBelow = false;
        CollisionChecker.edge = edge;
        CollisionChecker.obstacle = obstacle;
        if (!anyCornerInRange()) {
            return false;
        }
        for (Node2D corner : obstacle.corners) {
            Double evaluatedPt = edge.evaluate(corner.x);
            if (!Double.isNaN(evaluatedPt)) {
                if (evaluatedPt > corner.y) {
                    edgeAbove = true;
                } else if (evaluatedPt < corner.y) {
                    edgeBelow = true;
                }
            } else {
                if (corner.y > Math.max(edge.pt1.y, edge.pt2.y)) {
                    edgeAbove = true;
                } else if (corner.y < Math.max(edge.pt1.y, edge.pt2.y)) {
                    edgeBelow = true;
                }
            }
        }
        return edgeAbove && edgeBelow;
    }

    public static boolean anyCornerInRange() {
        boolean good = false;
        for (Node2D corner : obstacle.corners) {
            if (corner.x < Math.max(edge.pt1.x, edge.pt2.x) && corner.x > Math.min(edge.pt1.x, edge.pt2.x)) {
                if (corner.y < Math.max(edge.pt1.y, edge.pt2.y) && corner.y > Math.min(edge.pt1.y, edge.pt2.y)) {
                    good = true;
                }
            }
        }
        return good;
    }
}