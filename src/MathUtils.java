public class MathUtils {
    public static void main(String[] args) {
        // test average
        System.out.println("Average of 4 and 8: " + average(4, 8));

        // test slope
        System.out.println("Slope of (1,2) and (3,6): " + slope(1, 2, 3, 6));

        // test difference
        System.out.println("Difference of 10 and 3: " + difference(10, 3));

        // test square
        System.out.println("Square of 5: " + square(5));

        // test distance
        System.out.println("Distance between (0,0) and (3,4): " + distance(0, 0, 3, 4));

        // test overloaded add
        System.out.println("Add int: " + add(5, 3));
        System.out.println("Add double: " + add(5.5, 3.2));
    }

    public static double average(int x, int y) {
        return (x + y) / 2.0;
    }

    public static double slope(int x1, int y1, int x2, int y2) {
        return (double)(y2 - y1) / (x2 - x1);
    }

    public static int difference(int x, int y) {
        return x - y;
    }

    public static int square(int x) {
        return x * x;
    }

    public static double distance(int x1, int y1, int x2, int y2) {
        int dx = difference(x2, x1);
        int dy = difference(y2, y1);
        int dxSq = square(dx);
        int dySq = square(dy);
        int sum = dxSq + dySq;
        return Math.sqrt(sum);
    }

    public static int add(int x, int y) {
        return x + y;
    }

    public static double add(double x, double y) {
        return x + y;
    }
}

/*
Q1. Methods are useful because they make code shorter, easier to reuse, and less repetitive.
Q2. Static methods do not need an object to run, but non static ones do. For example multiply can be static while add in Calculator needs an object.
Q3. You use void when a method does something like printing or updating but does not return a value.
Q4. Method overloading works when two methods have the same name but different parameters. It helps because I can just use one name instead of remembering many.
Q5. Using my own methods in distance made me reuse the code and also made it easier to understand and fix later.
*/

