package PW2;

public class Point {
    private int x;
    private float y;

    public Point() {
    }

    public Point(int x, float y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(float y) {
        this.y = y;
    }

    //    public double distance() {
//        return Math.hypot(getX(), getY()); TASK4 IN EXERCIES 1
//    }
    //TASK 5
    //METHOD OVERLOADING
    public float distance(Point point) {
        if (point == null) {
            throw new IllegalArgumentException("point cannot be null");
        }
        double dx = this.x - point.x;
        double dy = this.y - point.y;
        return (float) Math.hypot(dx, dy);
    }

    // Should barycenter be static? Yes: a barycenter is a property of a set of points, not one Point instance (no 'this' state needed),
    // avoids misleading semantics (p1.barycenter(...) would imply p1 is weighted/involved), and allows calling Point.barycenter(points).
    public static Point barycenter(Point[] points) {
        if (points == null || points.length == 0) {
            throw new IllegalArgumentException("points cannot be null or empty");
        }

        double sumX = 0.0;
        double sumY = 0.0;
        int count = 0;

        for (Point p : points) {
            if (p == null) {
                throw new IllegalArgumentException("points cannot contain null elements");
            }
            sumX += p.x;
            sumY += p.y;
            count++;
        }

        int avgX = (int) Math.round(sumX / count);
        float avgY = (float) (sumY / count);
        return new Point(avgX, avgY);
    }

    public class Main {
        public static void main(String[] args) {
//            Point p = new Point();
//            p.setX(1);
//            p.setY(2.5f);
//
//            System.out.println("x = " + p.getX() + ", y = " + p.getY());
//            System.out.println("distance 2d euxlidian = " + p.distance());
            Point p1 = new Point(1, 2.5f);
            Point p2 = new Point(4, 6.5f);

            System.out.println("p1 distance to origin: " + p1.distance(p1)); //0.0
            System.out.println("p1 distance to p2:     " + p1.distance(p2));
        }
    }
//    public void translate(float dx, float dy) {
//        this.x = Math.round(this.x + dx); // or (int) (this.x + dx) if truncation is wanted
//        this.y = this.y + dy;
//    }
}

class Segment {
    private Point start;
    private Point end;

    public Segment(Point start, Point end) {
        if (start == null || end == null) {
            throw new IllegalArgumentException("start and end points cannot be null");
        }
        this.start = new Point(start.getX(), start.getY());
        this.end = new Point(end.getX(), end.getY());
    }

    // Can part of length() be delegated to Point? Yes: Point already owns x/y and distance(Point),
    // so delegating to start.distance(end) keeps single responsibility, avoids duplicated math, and matches the existing API.
    public float length() {
        return start.distance(end);
    }
}