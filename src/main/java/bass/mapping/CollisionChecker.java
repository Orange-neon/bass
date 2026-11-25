package bass.mapping;

import bass.geometry.Edge2D;

public class CollisionChecker {
    public static Edge2D edge;
    public static Obstacle obstacle;


    public static boolean edgeHitsObstacle(Edge2D edge, Obstacle obstacle) {
        CollisionChecker.edge = edge;
        CollisionChecker.obstacle = obstacle;
        boolean collides = false;

        for (Edge2D obstacleEdge : obstacle.edges) {
            if (obstacleEdge.intersectsWith(edge)) {
                collides = true;
            }
        }
        if (edgePartiallyWithinObstacle()) {
            collides = true;
        }
        if (edgeCrossesObstacleDiagonal()) {
            collides = true;
        }
        return collides;
    }

    public static boolean edgePartiallyWithinObstacle() {
        return (edge.pt1.x > obstacle.lowerLeftCorner.x && edge.pt1.x < obstacle.upperRightCorner.x
                && edge.pt1.y > obstacle.lowerLeftCorner.y && edge.pt1.y < obstacle.upperRightCorner.y)
                || (edge.pt2.x > obstacle.lowerLeftCorner.x && edge.pt2.x < obstacle.upperRightCorner.x
                && edge.pt2.y > obstacle.lowerLeftCorner.y && edge.pt2.y < obstacle.upperRightCorner.y);
    }

    public static boolean edgeCrossesObstacleDiagonal() {
        double x1 = Math.min(edge.pt1.x, edge.pt2.x);
        double x2 = Math.max(edge.pt1.x, edge.pt2.x);
        double y2 = Math.max(edge.pt1.y, edge.pt2.y);
        double y1 = Math.min(edge.pt1.y, edge.pt2.y);
        return x1 == obstacle.lowerLeftCorner.x
                && x2 == obstacle.upperRightCorner.x
                && y1 == obstacle.lowerLeftCorner.y
                && y2 == obstacle.upperRightCorner.y;
    }
}