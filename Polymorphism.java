public class Polymorphism {
    static class Shape {
        double area() {
            return 0;
        }

        String name() {
            return "Shape";
        }
    }

    static class Circle extends Shape {
        double r;

        Circle(double r) {
            this.r = r;
        }

        @Override
        double area() {
            return Math.PI * r * r;
        }

        @Override
        String name() {
            return "Circle";
        }
    }

    static class Rectangle extends Shape {
        double w, h;

        Rectangle(double w, double h) {
            this.w = w;
            this.h = h;
        }

        @Override
        double area() {
            return w * h;
        }

        @Override
        String name() {
            return "Rectangle";
        }
    }

    static class Triangle extends Shape {
        double b, h;

        Triangle(double b, double h) {
            this.b = b;
            this.h = h;
        }

        @Override
        double area() {
            return 0.5 * b * h;
        }

        @Override
        String name() {
            return "Triangle";
        }
    }

    static class Calculator {
        int add(int a, int b) {
            return a + b;
        }

        double add(double a, double b) {
            return a + b;
        }

        int add(int a, int b, int c) {
            return a + b + c;
        }
    }

    static void printArea(Shape s) {
        System.out.printf("%s area = %.2f%n", s.name(), s.area());
    }

    public static void main(String[] args) {
        Shape[] shapes = {new Circle(3), new Rectangle(4, 5), new Triangle(6, 2)};
        for (Shape s : shapes) printArea(s);

        Calculator calc = new Calculator();
        System.out.println(calc.add(2, 3));
        System.out.println(calc.add(2.5, 3.5));
        System.out.println(calc.add(1, 2, 3));
    }
}
