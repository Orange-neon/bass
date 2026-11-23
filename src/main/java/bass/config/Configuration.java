package bass.config;

import bass.geometry.Node2D;
import bass.mapping.Obstacle;

import java.util.ArrayList;
import java.util.List;

public class Configuration {
    public static double effectiveRobotRadius;
    public static List<Node2D> waypoints = new ArrayList<>();
    public static List<Obstacle> obstacles = new ArrayList<>();
    public Configuration(double r, List<Node2D> waypoints, List<Obstacle> obstacles) {
        effectiveRobotRadius = r;
        Configuration.waypoints = waypoints;
        Configuration.obstacles = obstacles;
    }
}
