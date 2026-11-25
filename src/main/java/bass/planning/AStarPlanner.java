package bass.planning;

import bass.config.Configuration;
import bass.geometry.Node2D;
import bass.geometry.PathNode2D;
import bass.mapping.WaypointMap;

import java.nio.file.Path;
import java.util.*;

public class AStarPlanner {
    private PriorityQueue<PathNode2D> q = new PriorityQueue<>(
            Comparator.comparingDouble(PathNode2D::cost)
    );
    private WaypointMap waypointMap;
    private Map<Node2D, Node2D> cameFrom = new HashMap<>();
    private Map<Node2D, Double> costSoFar = new HashMap<>();
    private PathResult result = new PathResult(new ArrayList<>());
    public AStarPlanner(WaypointMap waypointMap, Node2D starting, Node2D ending) {
        this.waypointMap = waypointMap;

        Node2D closeEnoughEnd = Astar(starting, ending);
        retrieveResult(starting, closeEnoughEnd);
    }

    //cuz cooler yk
    public Node2D Astar(Node2D start, Node2D end) {
        cameFrom.put(start, null);
        q.add(new PathNode2D(start, waypointMap.startingDirection, 0.0));
        costSoFar.put(start, 0.0);
        while (!q.isEmpty()) {
            PathNode2D currPNode = q.poll();
            Node2D curr = currPNode.node();
            if (curr.distTo(end) <= Configuration.effectiveRobotRadius) {
                return curr;
            }
            for (PathNode2D neighbor : waypointMap.generateNeighbors(curr)) {
                double neighborCost = costSoFar.get(curr) + neighbor.node().distTo(curr);
                if (!cameFrom.containsKey(neighbor.node()) || neighborCost < costSoFar.getOrDefault(neighbor.node(), Double.POSITIVE_INFINITY)) {
                    double turnPen = turnPen(neighbor, currPNode);
                    costSoFar.put(neighbor.node(), neighborCost);
                    double updatedCost = neighborCost + heuristic(neighbor.node(), end) + turnPen;
                    q.add(new PathNode2D(neighbor.node(), neighbor.direction(), updatedCost));
                    cameFrom.put(neighbor.node(), curr);
                }
            }
        }
        return start;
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
    public double turnPen(PathNode2D next, PathNode2D curr) {
        if (!next.direction().equals(curr.direction())) {
            return Configuration.effectiveRobotRadius / 4;
        }
        return 0.0;
    }
}
