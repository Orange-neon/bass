package bass;

import bass.config.Configuration;
import bass.geometry.Node2D;
import bass.mapping.WaypointMap;
import bass.planning.AStarPlanner;
import bass.planning.PathResult;

import java.util.List;

public class BassPlanner {
    private PathResult result;
    private AStarPlanner planner;
    private WaypointMap waypointMap;
    public BassPlanner(Node2D start, Node2D end) {
        waypointMap = new WaypointMap(Configuration.obstacles);

        planner = new AStarPlanner(waypointMap, start, end);
        result = planner.retrieveResult();
    }
    public BassPlanner(Node2D start, Node2D end, double startHeading) {
        waypointMap = new WaypointMap(Configuration.obstacles);
        waypointMap.addDirection(startHeading);
        planner = new AStarPlanner(waypointMap, start, end);
        result = planner.retrieveResult();
    }

    public PathResult getResult() {
        return result;
    }

    public List<Node2D> getResultList() {
        return result.getResultAsList();
    }
}