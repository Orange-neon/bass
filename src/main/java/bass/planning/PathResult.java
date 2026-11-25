package bass.planning;

import bass.geometry.Node2D;

import java.util.Collections;
import java.util.List;

public class PathResult {
    private List<Node2D> result;
    public static final PathResult NO_PATH = new PathResult(Collections.emptyList());
    public PathResult(List<Node2D> path) {
        result = path;
    }
    public List<Node2D> getResultAsList() {
        return result;
    }
    public void addPoint(Node2D pt) {
        result.add(pt);
    }
    public void reverse() {
        Collections.reverse(result);
    }
}