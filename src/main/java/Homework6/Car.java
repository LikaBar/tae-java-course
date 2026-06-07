/** @author Lika Barnabishvili */
package Homework6;

public class Car extends Vehicle{
    private int doors;

    public Car(String brand, int year, int doors) {
        super(brand, year);
        this.doors = doors;
    }

    @Override
    public void info() {
        System.out.println(brand + " " + year + ", " + doors + " doors");
    }

    public static void main(String[] args) {
        Car car = new Car("Ford", 2022, 4);
        car.info();
    }
}

