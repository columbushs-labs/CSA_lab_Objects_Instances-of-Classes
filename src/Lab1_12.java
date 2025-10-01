import java.awt.Point;

public class Lab1_12 {
    // Global Scope

    public static void main(String[] args) {
        System.out.println("Task 1: " + q1());
        System.out.println("Task 2: " + q2());
        System.out.println("Task 3: " + q3());
        System.out.println("Task 4: " + q4());
    }

    // 1. Create Point (5,10) and return coordinates
    public static String q1() {
        // TODO
        Point p1 = new Point(5, 10);
        String result = "" + p1.getX() + ", " + p1.getY();
        
        return result;
    }

    // 2. Move a Point (0,0) to (4,7) and return coordinates
    public static String q2() {
        // TODO
        Point p1 = new Point(0,0);
        p1.move(4, 7);
        return p1.toString();
    }

    // 3. Find distance between (0,0) and (3,4)
    public static double q3() {
        // TODO
        Point p1 = new Point(0,0);
        Point p2 = new Point(3, 4);

        // double distance = p1.distance(p2);

        return p1.distance(p2);
    }

    // 4. Show that two Points with same values are different objects
    public static  boolean q4() {
        // TODO
        Point p1 = new Point(0,0);
        Point p2 = new Point (0, 0);
        // Boolean result = p1 == p2; 
        boolean result = p1.equals(p2);
        return result ;
    }
}
