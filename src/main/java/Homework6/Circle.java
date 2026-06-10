/** @author Lika Barnabishvili */
package Homework6;

public class Circle extends Shape{
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {
        Rectangle r = new Rectangle(6, 8);
        Circle c = new Circle(5);

        System.out.println(r.area());
        System.out.printf("%.2f\n", c.area());
    }
}
