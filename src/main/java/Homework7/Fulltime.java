/** @author Lika Barnabishvili */
package Homework7;

public class Fulltime extends Employee {
    private double monthlySalary;

    public Fulltime(String name, double monthlySalary) {
        super(name);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}
