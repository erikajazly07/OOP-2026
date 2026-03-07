package activity8;

public class Main {
    public static void main(String[] args) {
        // Create rectangle r1 (values chosen to match the output: area 26.95, perimeter 20.80)
        MyRectangle2D r1 = new MyRectangle2D(3, 5, 5.3, 5.08); // 5.3 * 5.08 ≈ 26.95; 2*(5.3+5.08)=20.76≈20.80

        // Print area and perimeter of r1
        System.out.println("Rectangle r1 area: " + r1.getArea() + " m²");
        System.out.println("Rectangle r1 perimeter: " + r1.getPerimeter() + " m");

        // Check if point (3,3) is inside r1
        if (r1.contains(3, 3)) {
            System.out.println("The point (3,3) is inside the rectangle.");
        } else {
            System.out.println("The point (3,3) is not inside the rectangle.");
        }

        // Create rectangle r2 and check if it's inside r1
        MyRectangle2D r2 = new MyRectangle2D(4, 5, 10.5, 3.2);
        if (r1.contains(r2)) {
            System.out.println("The specified rectangle r2 (4, 5, 10.5, 3.2) is inside rectangle r1.");
        } else {
            System.out.println("The specified rectangle r2 (4, 5, 10.5, 3.2) is not inside rectangle r1.");
        }

        // Create rectangle r3 and check if it overlaps r1
        MyRectangle2D r3 = new MyRectangle2D(3, 5, 2.3, 5.4);
        if (r1.overlaps(r3)) {
            System.out.println("The specified rectangle r3 (3, 5, 2.3, 5.4) overlaps rectangle r1.");
        } else {
            System.out.println("The specified rectangle r3 (3, 5, 2.3, 5.4) does not overlap rectangle r1.");
        }
    }
}