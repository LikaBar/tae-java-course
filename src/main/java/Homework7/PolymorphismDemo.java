/** @author Lika Barnabishvili */
package Homework7;

public class PolymorphismDemo {
    public static void main(String[] args) {

        Animal[] animals = {
                new Dog("Bim"),
                new Cat("Nemo"),
                new Dog("Goldie"),
                new Cat("Pablo")
        };

        for (Animal a : animals) {

            if (a instanceof Dog) {
                System.out.print(a.name + " (Dog): ");
            } else if (a instanceof Cat) {
                System.out.print(a.name + " (Cat): ");
            }

            a.makeSound();
            a.sleep();
            System.out.println();
        }
    }
}
