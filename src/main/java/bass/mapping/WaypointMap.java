package bass.mapping;

import bass.geometry.Edge2D;
import bass.geometry.Node2D;

import java.util.*;

public class WaypointMap {
    public List<Node2D> waypoints = new ArrayList<>();
    public List<Obstacle> obstacles = new ArrayList<>();
    public Map<Node2D, List<Node2D>> adjacencyMap = new HashMap<>();
    public Node2D starting;
    public Node2D ending;
    public WaypointMap(List<Node2D> pts, List<Obstacle> obstacles) {
        waypoints = pts;
        this.obstacles = obstacles;
        constructAdjacencyMap();
    }
    public WaypointMap(List<Obstacle> obstacles, Node2D start, Node2D end) {
        this.obstacles = obstacles;
        for (Obstacle obstacle : obstacles) {
            waypoints.addAll(Arrays.asList(obstacle.corners));
        }
        if (!waypoints.contains(start)) {
            if (transformEndPositions(obstacles, start) != null) {
                starting = transformEndPositions(obstacles, start);
                waypoints.add(transformEndPositions(obstacles, start));
            } else {
                starting = start;
                waypoints.add(start);
            }
        }
        if (!waypoints.contains(end)) {
            if (transformEndPositions(obstacles, end) != null) {
                ending = transformEndPositions(obstacles, end);
                waypoints.add(transformEndPositions(obstacles, end));
            } else {
                ending = end;
                waypoints.add(end);
            }
        }
        constructAdjacencyMap();
    }

    public void updateWaypoints(List<Node2D> pts) {
        waypoints = pts;
    }

    public void updateObstacles(List<Obstacle> obstacles) {
        this.obstacles = obstacles;
    }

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
                boolean validEdge = true;
                for (Obstacle obstacle : obstacles) {
                    if (CollisionChecker.edgeHitsObstacle(edge, obstacle)) {
                        validEdge = false;
                    }
                }
                if (validEdge) {
                    List<Node2D> connectedNodes = adjacencyMap.get(node1);
                    connectedNodes.add(node2);
                    adjacencyMap.put(node1, connectedNodes);
                }
            }
        }
    }

    private Node2D transformEndPositions(List<Obstacle> obstacles, Node2D end) {
        Node2D newEnd = end;
        boolean validEnd = true;
        Map<Node2D, Double> distToEnd = new HashMap<>();
        for (Node2D someOtherNode : waypoints) {
            if (end.equals(someOtherNode)) {
                return newEnd;
            }
            Edge2D edge = new Edge2D(end, someOtherNode);

            for (Obstacle obstacle : obstacles) {
                if (CollisionChecker.nodeFullyWithinObstacle(end, obstacle)) {
                    validEnd = false;
                    for (Edge2D obstacleEdge : obstacle.edges) {
                        if (obstacleEdge.whereIntersectsWith(edge) != null) {
                            newEnd = obstacleEdge.whereIntersectsWith(edge);
                            if (!CollisionChecker.nodeWithinAnyOtherObstacle(newEnd, obstacles, obstacle)) {
                                distToEnd.put(newEnd,
                                        end.distTo(obstacleEdge.whereIntersectsWith(edge)));
                            }
                        }
                    }
                }
            }
        }

        if (validEnd) {
            return end;
        }
        if (!distToEnd.isEmpty()) {
            return Collections.min(
                    distToEnd.entrySet(),
                    Map.Entry.comparingByValue()
            ).getKey();
        }
        return null;
    }
}