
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
        
        // TODO
        Point p1 = new Point(5,10);
        return "("+p1.getX()+", "+p1.getY()+")";
    }

    // 2. Move a Point (0,0) to (4,7) and return coordinates
    public static String q2() {
        // TODO
        Point p1 = new Point(0, 0);
        p1.setLocation(4, 7);
        return "("+p1.getX()+", "+p1.getY()+")";
    }

    // 3. Find distance between (0,0) and (3,4)
    public static double q3() {
        // TODO
        Point p1 = new Point(0, 0);
        Point p2 = new Point(3, 4);
        return p1.distance(p2);
    }

    // 4. Show that two Points with same values are different objects
    public static String q4() {
        // TODO
        Point p1 = new Point();
        Point p2 = new Point();
        boolean result = p1 == p2;
        return "|Data: "+p1.equals(p2) + "| |Memory: " + result + "|";



    }



    }

