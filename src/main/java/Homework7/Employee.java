package Homework7;

public abstract class Empoyee {
    protected String name;

    public Empoyee(String name) {
        this.name = name;
    }

    public abstract double calculateSalary();

    public void printInfo() {
        System.out.println("Employee: " + name);
    }
}
