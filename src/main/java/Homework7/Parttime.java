/** @author Lika Barnabishvili */
package Homework7;

public class Parttime extends Employee{
    private double hourlyRate;
    private int hoursWorked;

    public Parttime(String name, double hourlyRate, int hoursWorked) {
        super(name);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }

    public static void main(String[] args) {

        Employee[] team = {
                new Fulltime("Lika", 3000),
                new Parttime("Nata", 20, 80)
        };

        for (Employee e : team) {
            e.printInfo();
            System.out.println(e.calculateSalary());
        }
    }
}
