package bass.config;

import bass.geometry.Node2D;
import bass.mapping.Obstacle;

import java.util.ArrayList;
import java.util.List;

public class Configuration {
    public static double effectiveRobotRadius;
    public static List<Node2D> rawWaypoints = new ArrayList<>();
    public static List<Obstacle> obstacles = new ArrayList<>();
    public Configuration(double r, List<Node2D> waypoints) {
        effectiveRobotRadius = 1.1 * r;
        Configuration.rawWaypoints = waypoints;
    }
    public Configuration(double r) {
        effectiveRobotRadius = 1.1 * r;
    }

    public void addObstacles(List<Obstacle> obstacles) {
        Configuration.obstacles = obstacles;
    }

    public void updateRawWaypoints(List<Node2D> newWaypoints) {
        Configuration.rawWaypoints = newWaypoints;
    }
}
