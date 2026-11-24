package bass.geometry;

import java.util.Objects;

public class Node2D {
    public final double x;
    public final double y;
    public Node2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distTo(Node2D pt) {
        return Math.hypot(pt.x-x, pt.y-y);
    }

    @Override
    public boolean equals(Object otherPt) {
        if (this == otherPt) {
            return true;
        }
        if (otherPt == null) {
            return false;
        }
        if (otherPt.getClass() != Node2D.class) {
            return false;
        }
        Node2D otherNode = (Node2D) otherPt;
        return Double.compare(this.x, otherNode.x) == 0 && Double.compare(this.y, otherNode.y) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.x, this.y);
    }
}