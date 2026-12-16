import java.util.*;

abstract class Shape {

    String name;

    Shape(String name) {
        this.name = name;
    }

    abstract double area();
}

class Circle extends Shape {

    double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {

    double length, width;

    Rectangle(double l,double w) {
        super("Rectangle");
        length = l;
        width = w;
    }

    double area() {
        return length * width;
    }
}

class Triangle extends Shape {

    double base,height;

    Triangle(double base,double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    double area() {
        return 0.5 * base * height;
    }
}

public class AreaCalculator {
    public static void main(String[] args) {

        ArrayList<Shape> shapes =
                new ArrayList<>();

        shapes.add(new Circle(4));
        shapes.add(new Rectangle(5,6));
        shapes.add(new Triangle(10,4));

        Shape largest = shapes.get(0);

        for(Shape s : shapes) {

            System.out.println(
                    s.name + " Area = "
                            + s.area());

            if(s.area() > largest.area())
                largest = s;
        }

        System.out.println(
                "Largest Shape: "
                + largest.name);
    }
}