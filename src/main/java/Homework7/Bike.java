/** @author Lika Barnabishvili */
package Homework7;

public class Bike extends Vehicle{
    public Bike(String brand) {
        super(brand);
    }

    @Override
    public void start() {
        System.out.println(brand + " pedaling...");
    }

    public static void main(String[] args) {

        Car car = new Car("Toyota");
        car.start();

        Bike bike = new Bike("Ninja");
        bike.stop();
    }
}
