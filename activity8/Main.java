package activity8;

public class Main {
    public static void main(String[] args) {
        // Create rectangles
        MyRectangle2D rect1 = new MyRectangle2D(0, 0, 4, 4);
        MyRectangle2D rect2 = new MyRectangle2D(1, 1, 2, 2);
        MyRectangle2D rect3 = new MyRectangle2D(3, 3, 2, 2);
        MyRectangle2D rect4 = new MyRectangle2D(-2, -2, 2, 2);
        MyRectangle2D rect5 = new MyRectangle2D(0, 0, 1, 1);

        // Test if rect2 is inside rect1
        System.out.println("rect2 inside rect1? " + rect1.contains(rect2)); // Expected: true

        // Test if rect3 is inside rect1
        System.out.println("rect3 inside rect1? " + rect1.contains(rect3)); // Expected: false

        // Test overlap between rect1 and rect3
        System.out.println("rect1 overlaps rect3? " + rect1.overlaps(rect3)); // Expected: true

        // Test overlap between rect1 and rect4
        System.out.println("rect1 overlaps rect4? " + rect1.overlaps(rect4)); // Expected: true

        // Test if rect5 is inside rect1
        System.out.println("rect5 inside rect1? " + rect1.contains(rect5)); // Expected: true

        // Test if a point is inside rect1
        System.out.println("Point (0,0) inside rect1? " + rect1.contains(0, 0)); // Expected: true
        System.out.println("Point (2,2) inside rect1? " + rect1.contains(2, 2)); // Expected: true
        System.out.println("Point (3,3) inside rect1? " + rect1.contains(3, 3)); // Expected: false

        // Additional tests for edge cases
        System.out.println("Point on edge (2,0) inside rect1? " + rect1.contains(2, 0)); // Expected: true
        System.out.println("Point outside (-3,0) inside rect1? " + rect1.contains(-3, 0)); // Expected: false
    }
}