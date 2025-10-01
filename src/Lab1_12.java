
import java.awt.Point;

public class Lab1_12 {
    public static void main(String[] args) {
        System.out.println("Task 1: " + q1());
        System.out.println("Task 2: " + q2());
        System.out.println("Task 3: " + q3());
        System.out.println("Task 4: " + q4());
    }

    // 1. Create Point (5,10) and return coordinates
    public static String q1() {
        // create a Point at (5,10) and return its coordinates as a string
        Point p = new Point(5, 10);
        String result =  "" + p.getX() + ", " + p.getY();
        return result;
    }

    // 2. Move a Point (0,0) to (4,7) and return coordinates
    public static String q2() {
        // start at (0,0), move to (4,7) and return coordinates
        Point p = new Point(0, 0);
        p.setLocation(4, 7);
        String result =  "" + p.getX() + ", " + p.getY();
        return result;
    }

    // 3. Find distance between (0,0) and (3,4)
    public static double q3() {
        // distance between (0,0) and (3,4)
        Point a = new Point(0, 0);
        Point b = new Point(3, 4);
        return a.distance(b);
    }

    // 4. Show that two Points with same values are different objects
    public static String q4() {
        // two Points with same coordinates are equal by value but are different objects
        Point p1 = new Point(2, 3);
        Point p2 = new Point(2, 3);
        boolean sameReference = (p1 == p2);
        boolean equalValues = p1.equals(p2);
        return "p1 == p2: " + sameReference + "; p1.equals(p2): " + equalValues;
    }
}
