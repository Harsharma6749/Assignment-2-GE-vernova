package com.bridgelabz.linecomparison;

public class LineComparison {

    public static void main(String[] args) {

        System.out.println("Welcome to Line Comparison Computation Program");

        int x1 = 1, y1 = 2;
        int x2 = 4, y2 = 6;

        int x3 = 1, y3 = 1;
        int x4 = 3, y4 = 4;

        double len1 = length(x1, y1, x2, y2);
        double len2 = length(x3, y3, x4, y4);

        System.out.println("Line 1 length: " + len1);
        System.out.println("Line 2 length: " + len2);

        equal(len1, len2);
        compare(len1, len2);
    }

    static double length(int a, int b, int c, int d) {
        return Math.sqrt(Math.pow(c - a, 2) + Math.pow(d - b, 2));
    }

    static void equal(double l1, double l2) {
        if (Double.compare(l1, l2) == 0) {
            System.out.println("Both lines are equal");
        } else {
            System.out.println("Both lines are not equal");
        }
    }

    static void compare(double l1, double l2) {
        int r = Double.compare(l1, l2);

        if (r > 0) {
            System.out.println("Line 1 is greater than Line 2");
        } else if (r < 0) {
            System.out.println("Line 1 is less than Line 2");
        } else {
            System.out.println("Both lines are equal");
        }
    }
}
