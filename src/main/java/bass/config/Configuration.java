package bass.config;

import bass.geometry.Node2D;
import bass.geometry.Rect;
import bass.mapping.Bounds;
import bass.mapping.Obstacle;

import java.util.ArrayList;
import java.util.List;

public class Configuration {
    public double effectiveRobotRadius;
    public List<Node2D> rawWaypoints = new ArrayList<>();
    public List<Obstacle> obstacles = new ArrayList<>();
    public  Rect bounds = new Bounds(new Node2D(0,0), 141.5, 141.5);
    public Configuration(double r, List<Node2D> waypoints) {
        effectiveRobotRadius = 1.1 * r;
        this.rawWaypoints = waypoints;
    }
    public Configuration(double r) {
        effectiveRobotRadius = 1.1 * r;
        obstacles.add(new Obstacle(new Node2D(46, 50), 2.6000000000000014, 41.400000000000006, effectiveRobotRadius));
        obstacles.add(new Obstacle(new Node2D(93.9, 50), 2.5999999999999943, 41.400000000000006, effectiveRobotRadius));
        obstacles.add(new Obstacle(new Node2D(43.4, 137.7), 6.700000000000003, 3.8000000000000114, effectiveRobotRadius));
        obstacles.add(new Obstacle(new Node2D(137.7, 91.4), 3.8000000000000114, 6.699999999999989, effectiveRobotRadius));
        obstacles.add(new Obstacle(new Node2D(91.15, 0), 6.6499999999999915, 3.8, effectiveRobotRadius));
        obstacles.add(new Obstacle(new Node2D(0, 43.65), 3.8, 6.700000000000003, effectiveRobotRadius));
        obstacles.add(new Obstacle(new Node2D(0, 0), 0.6912768871753248, 141.5, effectiveRobotRadius));
        obstacles.add(new Obstacle(new Node2D(0, 140.76995992288963), 141.08867948457794, 0.7300400771103739, effectiveRobotRadius));
        obstacles.add(new Obstacle(new Node2D(0, 0), 139.93655133928573, 0.35102221996753247, effectiveRobotRadius));
        obstacles.add(new Obstacle(new Node2D(140.74268212256496, 0.8133091517857144), 0.7573178774350424, 140.68669084821428, effectiveRobotRadius));
    }
    public Configuration(double r, Bounds bounds) {
        effectiveRobotRadius = 1.1 * r;
        obstacles.add(new Obstacle(new Node2D(46, 50), 2.6000000000000014, 41.400000000000006, effectiveRobotRadius));
        obstacles.add(new Obstacle(new Node2D(93.9, 50), 2.5999999999999943, 41.400000000000006, effectiveRobotRadius));
        obstacles.add(new Obstacle(new Node2D(43.4, 137.7), 6.700000000000003, 3.8000000000000114, effectiveRobotRadius));
        obstacles.add(new Obstacle(new Node2D(137.7, 91.4), 3.8000000000000114, 6.699999999999989, effectiveRobotRadius));
        obstacles.add(new Obstacle(new Node2D(91.15, 0), 6.6499999999999915, 3.8, effectiveRobotRadius));
        obstacles.add(new Obstacle(new Node2D(0, 43.65), 3.8, 6.700000000000003, effectiveRobotRadius));
        obstacles.add(new Obstacle(new Node2D(0, 0), 0.6912768871753248, 141.5, effectiveRobotRadius));
        obstacles.add(new Obstacle(new Node2D(0, 140.76995992288963), 141.08867948457794, 0.7300400771103739, effectiveRobotRadius));
        obstacles.add(new Obstacle(new Node2D(0, 0), 139.93655133928573, 0.35102221996753247, effectiveRobotRadius));
        obstacles.add(new Obstacle(new Node2D(140.74268212256496, 0.8133091517857144), 0.7573178774350424, 140.68669084821428, effectiveRobotRadius));
        this.bounds = bounds;
    }

    public void updateObstacles(List<Obstacle> obstacles) {
        this.obstacles = obstacles;
    }

    public void updateRawWaypoints(List<Node2D> newWaypoints) {
        this.rawWaypoints = newWaypoints;
    }
}
