/** @author Lika Barnabishvili */
package Homework7;

public class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println("Meow!");
    }

    public static void main(String[] args) {
        Cat c = new Cat("Nemo");
        c.makeSound();
        c.sleep();
    }
}
