abstract class Shape {
    abstract double area();
    void describe() {
        System.out.println("A shape has an area.");
    }
}

class Circle extends Shape {
    private final double radius;
    Circle(double radius) { this.radius = radius; }
    double area() { return Math.PI * radius * radius; }
}

public class Program1 {
    public static void main(String[] args) {
        Circle circle = new Circle(3);
        circle.describe();
        System.out.println("Area: " + circle.area());
    }
}
