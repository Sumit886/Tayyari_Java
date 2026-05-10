package JavaLab;
import java.util.Scanner;

class Area {

    double area(double r) {
        return 3.14 * r * r;
    }

    double area(double l, double b) {
        return l * b;
    }

    double area(double a, double b, double c) {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Area ar = new Area();

        System.out.print("Enter radius of circle: ");
        double r = sc.nextDouble();
        System.out.println("Area of Circle = " + ar.area(r));

        System.out.print("Enter length and breadth of square: ");
        double l = sc.nextDouble();
        double b = sc.nextDouble();
        System.out.println("Area of Square = " + ar.area(l, b));

        System.out.print("Enter three sides of triangle: ");
        double a = sc.nextDouble();
        double c = sc.nextDouble();
        double d = sc.nextDouble();
        System.out.println("Area of Triangle = " + ar.area(a, c, d));
    }
}
