package bass.mapping;

import bass.geometry.Edge2D;
import bass.geometry.Node2D;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CollisionChecker {
    public static Edge2D edge;
    public static Obstacle obstacle;


    public static boolean edgeHitsObstacle(Edge2D edge, Obstacle obstacle) {
        CollisionChecker.edge = edge;
        CollisionChecker.obstacle = obstacle;
        double[] xIntersectT = {0,1};
        double[] yIntersectT = {0,1};
        double dx = (edge.getX2() - edge.getX1());
        double dy = (edge.getY2() - edge.getY1());
        if (dx == 0) {
            if (edge.getX1() <= obstacle.lowerLeftCorner.x || edge.getX1() >= obstacle.upperRightCorner.x) {
                return false;
            }
        } else {
            xIntersectT[0] = (obstacle.lowerLeftCorner.x - edge.getX1()) / (edge.getX2() - edge.getX1());
            xIntersectT[1] = (obstacle.upperRightCorner.x - edge.getX1()) / (edge.getX2() - edge.getX1());
            Arrays.sort(xIntersectT);
            xIntersectT[0] = Math.max(xIntersectT[0], 0);
            xIntersectT[1] = Math.min(xIntersectT[1], 1);
        }

        if (dy == 0) {
            if (edge.getY1() <= obstacle.lowerLeftCorner.y || edge.getY1() >= obstacle.upperRightCorner.y) {
                return false;
            }
        } else {
            yIntersectT[0] = (obstacle.lowerLeftCorner.y - edge.getY1()) / (edge.getY2() - edge.getY1());
            yIntersectT[1] = (obstacle.upperRightCorner.y - edge.getY1()) / (edge.getY2() - edge.getY1());
            Arrays.sort(yIntersectT);
            yIntersectT[0] = Math.max(yIntersectT[0], 0);
            yIntersectT[1] = Math.min(yIntersectT[1], 1);
        }

        double tEnter = Math.max(xIntersectT[0], yIntersectT[0]);
        double tExit  = Math.min(xIntersectT[1], yIntersectT[1]);
        return tEnter < tExit;
    }

    public static List<Node2D> whereEdgeHitsObstacle(Edge2D edge, Obstacle obstacle) {
        List<Node2D> allIntersections = new ArrayList<>();;
        if (!edgeHitsObstacle(edge, obstacle)) {
            return null;
        }
        for (Edge2D obstacleEdge : obstacle.edges) {
            if (edge.whereIntersectsWith(obstacleEdge) != null) {
                allIntersections.add(edge.whereIntersectsWith(obstacleEdge));
            }
        }
        return allIntersections;
    }
    public static boolean nodeFullyWithinObstacle(Node2D node, Obstacle obstacle) {
        return (node.x > obstacle.lowerLeftCorner.x && node.x < obstacle.upperRightCorner.x
                && node.y > obstacle.lowerLeftCorner.y && node.y < obstacle.upperRightCorner.y);
    }

    public static boolean edgePartiallyWithinObstacle() {
        return (edge.pt1.x > obstacle.lowerLeftCorner.x && edge.pt1.x < obstacle.upperRightCorner.x
                && edge.pt1.y > obstacle.lowerLeftCorner.y && edge.pt1.y < obstacle.upperRightCorner.y)
                || (edge.pt2.x > obstacle.lowerLeftCorner.x && edge.pt2.x < obstacle.upperRightCorner.x
                && edge.pt2.y > obstacle.lowerLeftCorner.y && edge.pt2.y < obstacle.upperRightCorner.y);
    }
    public static boolean edgePartiallyWithinObstacle(Edge2D edge, Obstacle obstacle) {
        return (edge.pt1.x > obstacle.lowerLeftCorner.x && edge.pt1.x < obstacle.upperRightCorner.x
                && edge.pt1.y > obstacle.lowerLeftCorner.y && edge.pt1.y < obstacle.upperRightCorner.y)
                || (edge.pt2.x > obstacle.lowerLeftCorner.x && edge.pt2.x < obstacle.upperRightCorner.x
                && edge.pt2.y > obstacle.lowerLeftCorner.y && edge.pt2.y < obstacle.upperRightCorner.y);
    }

    private static boolean edgeCrossesObstacleDiagonal() {
        double x1 = Math.min(edge.pt1.x, edge.pt2.x);
        double x2 = Math.max(edge.pt1.x, edge.pt2.x);
        double y2 = Math.max(edge.pt1.y, edge.pt2.y);
        double y1 = Math.min(edge.pt1.y, edge.pt2.y);
        return x1 == obstacle.lowerLeftCorner.x
                && x2 == obstacle.upperRightCorner.x
                && y1 == obstacle.lowerLeftCorner.y
                && y2 == obstacle.upperRightCorner.y;
    }

    public static boolean nodeWithinAnyOtherObstacle(Node2D node, List<Obstacle> obstacles, Obstacle exception) {
        boolean collides = false;
        for (Obstacle obstacle : obstacles) {
            if (nodeFullyWithinObstacle(node, obstacle) && !obstacle.equals(exception)) {
                collides = true;
                break;
            }
        }
        return collides;
    }
}