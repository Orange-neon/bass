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
    private Configuration configuration;
    public BassPlanner(Configuration configuration) {
        this.configuration = configuration;
    }
    public PathResult findPath(Node2D start, Node2D end, double startHeading) {
        waypointMap = new WaypointMap(configuration, start, end);
        planner = new AStarPlanner(waypointMap, start, end);
        result = planner.retrieveResult();
        return result;
    }

    public List<Node2D> getResultList() {
        return result.getResultAsList();
    }
}