/** @author Lika Barnabishvili */
package Homework7;

public class Circle implements Shape{
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {

        Shape s1 = new Rectangle(6, 7);
        System.out.println(s1.area());

        Shape s2 = new Circle(2);
        System.out.printf("%.2f%n", s2.area());
    }

}
