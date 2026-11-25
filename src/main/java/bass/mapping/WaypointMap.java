package bass.mapping;

import bass.config.Configuration;
import bass.geometry.Edge2D;
import bass.geometry.Node2D;
import bass.geometry.PathNode2D;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WaypointMap {
    public List<Node2D> waypoints = new ArrayList<>();
    public List<Obstacle> obstacles = new ArrayList<>();
    public List<Double> directions = new ArrayList<>(List.of(0.0, 45.0, 90.0, 135.0, 180.0, 215.0, 270.0, 315.0));
    public double magnitude = Configuration.effectiveRobotRadius / 2;
    public Map<Node2D, List<Node2D>> adjacencyMap = new HashMap<>();
    public double startingDirection;

    public WaypointMap(List<Obstacle> obstacles) {
        this.obstacles = obstacles;
        //constructAdjacencyMap();
    }

    public List<PathNode2D> generateNeighbors(Node2D curr) {
        List<PathNode2D> neighbors = new ArrayList<>();
        for (Double heading : directions) {
            PathNode2D newPt = new PathNode2D(new Node2D(curr.x + Math.cos(Math.toRadians(heading)) * magnitude,
                    curr.y + Math.sin(Math.toRadians(heading)) * magnitude), heading, Double.NaN);
            if (!hitsAnyObstacle(new Edge2D(curr, newPt.node()))) {
                neighbors.add(newPt);
            }
        }
        return neighbors;
    }

    public void updateObstacles(List<Obstacle> obstacles) {
        this.obstacles = obstacles;
        //constructAdjacencyMap();
    }
    /*
    public void constructAdjacencyMap() {
        adjacencyMap.clear();
        for (Node2D node : waypoints) {
            adjacencyMap.put(node, new ArrayList<>());
        }
        for (Node2D node1 : waypoints) {
            for (Node2D node2 : waypoints) {
                if (node1.equals(node2)) {
                    continue;
                }
                Edge2D edge = new Edge2D(node1, node2);
                if (!hitsAnyObstacle(edge)) {
                    List<Node2D> connectedNodes = adjacencyMap.get(node1);
                    connectedNodes.add(node2);
                    adjacencyMap.put(node1, connectedNodes);
                }
            }
        }
    }

     */
    public boolean hitsAnyObstacle(Edge2D edge) {
        boolean hits = false;
        for (Obstacle obstacle : obstacles) {
            if (CollisionChecker.edgeHitsObstacle(edge, obstacle)) {
                hits = true;
            }
        }
        return hits;
    }

    public void addDirection(double dir) {
        if (!directions.contains(dir)) {
            startingDirection = dir;
            directions.addFirst(dir);
        }
    }
}