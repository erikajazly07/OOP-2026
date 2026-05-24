package activity10;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // 1. Create an ArrayList of GeometricObjects
        ArrayList<GeometricObject> shapes = new ArrayList<>();

        shapes.add(new Circle(5.0, "red", true));
        shapes.add(new Circle(5.0, "blue", false)); // Similar radius to first
        shapes.add(new Rectangle(2.0, 4.0, "green", true));
        shapes.add(new Rectangle(10.0, 5.0, "yellow", false));

        // 2. Iterate and print using Polymorphism
        System.out.println("--- Shape Details ---");
        for (GeometricObject shape : shapes) {
            System.out.println(shape.toString());
            System.out.printf("Area: %.2f | Perimeter: %.2f\n\n", 
                               shape.getArea(), shape.getPerimeter());
        }

        // 3. Demonstrate equals() method
        System.out.println("--- Equality Checks ---");
        boolean circleMatch = shapes.get(0).equals(shapes.get(1));
        System.out.println("Are Circle 1 and Circle 2 equal? " + circleMatch);

        Rectangle rect1 = new Rectangle(2.0, 4.0);
        System.out.println("Does Rectangle 1 match a new 2x4 Rectangle? " + shapes.get(2).equals(rect1));
    }
}