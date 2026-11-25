package bass.config;

import bass.mapping.Obstacle;

import java.util.ArrayList;
import java.util.List;

public class Configuration {
    public static double effectiveRobotRadius;
    public static List<Obstacle> obstacles = new ArrayList<>();
    public Configuration(double r) {
        effectiveRobotRadius = r;
    }

    public void addObstacles(List<Obstacle> obstacles) {
        Configuration.obstacles = obstacles;
    }

}
