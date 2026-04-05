package activity10;

public class Circle extends GeometricObject {
    private double radius;

    public Circle() {
        this.radius = 1.0;
    }

    public Circle(double radius) {
        this.radius = radius;
    }

    public Circle(double radius, String color, boolean filled) {
        super(color, filled);
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return radius * radius * Math.PI;
    }

    @Override
    public double getPerimeter() {
        return 2 * radius * Math.PI;
    }

    @Override
    public String toString() {
        return "Circle with radius " + radius + ", color: " + getColor();
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof Circle) {
            return this.radius == ((Circle) o).radius;
        }
        return false;
    }
}