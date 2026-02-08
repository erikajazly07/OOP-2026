package practice.week2;

public class Circle{
    double radius;
    static double PI = 3.1416;

    public Circle() {
    }
    
    public Circle (double radius){
        this.radius = radius;
    }

    double  getArea(){
        return PI * (radius * radius);
    }
}