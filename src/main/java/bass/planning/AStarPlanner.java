package bass.planning;

import bass.geometry.Node2D;
import bass.mapping.WaypointMap;

import java.util.*;

public class AStarPlanner {
    private static final class Point {
        private final Node2D node;
        private final double cost;

        private Point(Node2D node, double cost) {
            this.node = node;
            this.cost = cost;
        }

        private double cost() {
            return cost;
        }
    }
    private PriorityQueue<Point> q = new PriorityQueue<>(
            Comparator.comparingDouble(Point::cost)
    );
    private Map<Node2D, List<Node2D>> adjacencyMap = new HashMap<>();
    private Map<Node2D, Node2D> cameFrom = new HashMap<>();
    private Map<Node2D, Double> costSoFar = new HashMap<>();
    private PathResult result = new PathResult(new ArrayList<>());
    public AStarPlanner(WaypointMap waypointMap, Node2D starting, Node2D ending) {
        adjacencyMap = waypointMap.adjacencyMap;
        cameFrom.put(waypointMap.starting, null);
        q.add(new Point(waypointMap.starting, 0.0));
        costSoFar.put(waypointMap.starting, 0.0);
        Astar(waypointMap.starting, waypointMap.ending);
        retrieveResult(waypointMap.starting, waypointMap.ending);
    }

    //cuz cooler yk
    public void Astar(Node2D start, Node2D end) {
        while (!q.isEmpty()) {
            Node2D curr = q.poll().node;
            if (curr.equals(end)) {
                break;
            }
            for (Node2D neighbor : adjacencyMap.get(curr)) {
                double neighborCost = costSoFar.get(curr) + neighbor.distTo(curr);
                if (!cameFrom.containsKey(neighbor) || neighborCost < costSoFar.getOrDefault(neighbor, Double.POSITIVE_INFINITY)) {
                    costSoFar.put(neighbor, neighborCost);
                    double priority = neighborCost + heuristic(neighbor, end);
                    q.add(new Point(neighbor, priority));
                    cameFrom.put(neighbor, curr);
                }
            }
        }
    }

    public void retrieveResult(Node2D start, Node2D end) {
        Node2D curr = end;
        if (!cameFrom.containsKey(end)) {
            result = PathResult.NO_PATH;
            return;
        }
        while (!curr.equals(start)) {
            result.addPoint(curr);
            curr = cameFrom.get(curr);
        }
        result.addPoint(start);
        result.reverse();
    }
    public PathResult retrieveResult() {
        return result;
    }

    public double heuristic(Node2D curr, Node2D end) {
        return curr.distTo(end);
    }
}
