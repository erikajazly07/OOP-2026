package activity8;

public class MyRectangle2D {
    // Data fields
    double x;
    double y;
    double width;
    double height;

    // No-arg constructor
    public MyRectangle2D() {
        x = 0;
        y = 0;
        width = 1;
        height = 1;
    }

    // Constructor with specified parameters
    public MyRectangle2D(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    // Getter methods
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    // Setter methods
    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    // Calculate area
    public double getArea() {
        return width * height;
    }

    // Calculate perimeter
    public double getPerimeter() {
        return 2 * (width + height);
    }

    // Check if a point is inside the rectangle
    public boolean contains(double x, double y) {
        double left = this.x - width / 2;
        double right = this.x + width / 2;
        double bottom = this.y - height / 2;
        double top = this.y + height / 2;
        return x >= left && x <= right && y >= bottom && y <= top;
    }

    // Check if another rectangle is inside this rectangle
    public boolean contains(MyRectangle2D r) {
        double rLeft = r.x - r.width / 2;
        double rRight = r.x + r.width / 2;
        double rBottom = r.y - r.height / 2;
        double rTop = r.y + r.height / 2;

        double thisLeft = this.x - this.width / 2;
        double thisRight = this.x + this.width / 2;
        double thisBottom = this.y - this.height / 2;
        double thisTop = this.y + this.height / 2;

        return rLeft >= thisLeft && rRight <= thisRight && rBottom >= thisBottom && rTop <= thisTop;
    }

    // Check if two rectangles overlap
    public boolean overlaps(MyRectangle2D r) {
        double rLeft = r.x - r.width / 2;
        double rRight = r.x + r.width / 2;
        double rBottom = r.y - r.height / 2;
        double rTop = r.y + r.height / 2;

        double thisLeft = this.x - this.width / 2;
        double thisRight = this.x + this.width / 2;
        double thisBottom = this.y - this.height / 2;
        double thisTop = this.y + this.height / 2;

        return !(rLeft > thisRight || rRight < thisLeft || rBottom > thisTop || rTop < thisBottom);
    }
}