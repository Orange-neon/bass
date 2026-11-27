package bass.geometry;

public class Edge2D {
    public final Node2D pt1;
    public final Node2D pt2;
    private double m;
    private double x1;
    private double y1;
    private double x2;
    private double y2;
    private Double b;
    private boolean isVert = false;
    public Edge2D(Node2D pt1, Node2D pt2) {
        this.pt1 = pt1;
        this.pt2 = pt2;
        x1 = pt1.x;
        x2 = pt2.x;
        y1 = pt1.y;
        y2 = pt2.y;
        if (x1 == x2) {
            isVert = true;
        } else {
            this.m = (y2 - y1) / (x2 - x1);
        }
        b = evaluate(0);
    }
    public Double evaluate(double x) {
        if (!isVert) {
            return m * (x - x1) + y1;
        }
        //returns NaN only if the line is vertical, does that for every input of x then
        return Double.NaN;
    }
    public Double evaluateVertMax(double x) {
        if (isVert && x == x1) {
            return Math.max(y1, y2);
        }
        return Double.NaN;
    }
    public Double evaluateVertMin(double x) {
        if (isVert && x == x1) {
            return Math.min(y1, y2);
        }
        return Double.NaN;
    }

    public Double solveFor(double y) {
        if (!isVert) {
            if (m == 0 && y != this.y1) {
                return Double.NaN;
            }
            return (y - y1) / m + x1;
        } else {
            return x1;
        }
    }

    public boolean intersectsWith(Edge2D other) {
        if (this.isVert) {
            if (other.isVert) {
                if (this.x1 == other.x1) {
                    return false;
                }
                return this.x1 == other.x1 && (this.ptYInYrange(other.y1) || this.ptYInYrange(other.y2)
                                                || other.ptYInYrange(this.y1) || other.ptYInYrange(this.y2));
            } else {
                return other.ptXInXrange(this.x1)
                        && this.ptYInYrange(other.evaluate(this.x1));
            }
        } else {
            if (other.isVert) {
                return this.ptXInXrange(other.x1)
                        && other.ptYInYrange(this.evaluate(other.x1));
            } else {
                if (this.m == other.m) {
                    if (!Double.isNaN(this.b) && !Double.isNaN(other.b)) {
                        if (this.b.equals(other.b)) {
                            return false;
                        }
                        if (this.b.equals(other.b)  && (this.ptXInXrange(other.x1) || this.ptXInXrange(other.x2)
                                || other.ptXInXrange(this.x1) || other.ptXInXrange(this.x2))) {
                            return true;
                        }
                    }
                    return false;
                }
                double intersectX = (other.y1 - this.y1 - other.m * other.x1 + this.m * this.x1) / (this.m - other.m);
                return this.ptXInXrange(intersectX) && other.ptXInXrange(intersectX);
            }
        }
    }

    public Node2D whereIntersectsWith(Edge2D other) {
        if (!intersectsWith(other)) {
            return null;
        }
        if (this.isVert) {
            if (other.isVert) {
                return null;
            } else {
                return new Node2D(x1, other.evaluate(this.x1));
            }
        } else {
            if (other.isVert) {
                return new Node2D(other.x1, this.evaluate(other.x1));
            } else {
                if (this.m == other.m) {
                    return null;
                }

                double intersectX = (other.y1 - this.y1 - other.m * other.x1 + this.m * this.x1) / (this.m - other.m);
                if (this.m == 0.0) {
                    return new Node2D(intersectX, this.y1);
                }
                return new Node2D(intersectX, other.evaluate(intersectX));
            }
        }
    }

    public boolean ptXInXrange(double x) {
        return x < Math.max(this.x1, this.x2) && x > Math.min(this.x1, this.x2);
    }
    public boolean ptYInYrange(double y) {
        return y < Math.max(this.y1, this.y2) && y > Math.min(this.y1, this.y2);
    }

    public double getX1() {
        return x1;
    }
    public double getX2() {
        return x2;
    }
    public double getY1() {
        return y1;
    }public double getY2() {
        return y2;
    }
}
