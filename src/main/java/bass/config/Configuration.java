package bass.config;

import bass.geometry.Node2D;
import bass.geometry.Rect;
import bass.mapping.Bounds;
import bass.mapping.Obstacle;

import java.util.ArrayList;
import java.util.List;

public class Configuration {
    public static double effectiveRobotRadius;
    public static List<Node2D> rawWaypoints = new ArrayList<>();
    public static List<Obstacle> obstacles = new ArrayList<>();
    public static Rect bounds = new Bounds(new Node2D(0,0), 141.5, 141.5);
    public Configuration(double r, List<Node2D> waypoints) {
        effectiveRobotRadius = 1.1 * r;
        Configuration.rawWaypoints = waypoints;
    }
    public Configuration(double r) {
        effectiveRobotRadius = 1.1 * r;
    }
    public Configuration(double r, Bounds bounds) {
        effectiveRobotRadius = 1.1 * r;
        Configuration.bounds = bounds;
    }

    public void addObstacles(List<Obstacle> obstacles) {
        Configuration.obstacles = obstacles;
    }

    public void updateRawWaypoints(List<Node2D> newWaypoints) {
        Configuration.rawWaypoints = newWaypoints;
    }
}
