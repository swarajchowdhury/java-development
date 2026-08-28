import java.util.*;

abstract class Shape {
    abstract double calculateArea();
    abstract double calculatePerimeter();
}

class Circle extends Shape {
    double r;
    Circle(double r) { this.r = r; }
    double calculateArea() { return Math.PI * r * r; }
    double calculatePerimeter() { return 2 * Math.PI * r; }
}

class Rectangle extends Shape {
    double l, w;
    Rectangle(double l, double w) { this.l = l; this.w = w; }
    double calculateArea() { return l * w; }
    double calculatePerimeter() { return 2 * (l + w); }
}

class Triangle extends Shape {
    double a, b, c;
    Triangle(double a, double b, double c) { this.a = a; this.b = b; this.c = c; }
    double calculateArea() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
    double calculatePerimeter() { return a + b + c; }
}

public class ShapeSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Shape[] shapes = new Shape[n];
        for (int i = 0; i < n; i++) {
            String type = sc.next();
            if (type.equals("Circle")) shapes[i] = new Circle(sc.nextDouble());
            else if (type.equals("Rectangle")) shapes[i] = new Rectangle(sc.nextDouble(), sc.nextDouble());
            else shapes[i] = new Triangle(sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        }
        for (int i = 0; i < n; i++) {
            System.out.println("Shape " + (i + 1) + ": " + shapes[i].getClass().getSimpleName());
            System.out.printf("Area: %.2f\n", shapes[i].calculateArea());
            System.out.printf("Perimeter: %.2f\n\n", shapes[i].calculatePerimeter());
        }
    }
}
