/** @author Lika Barnabishvili */
package Homework6;

public class Student {
    private String name;
    private int[] grades;

    public Student(String name, int[] grades) {
        this.name = name;
        this.grades = grades;
    }

    public double averageGrade() {
        int sum = 0;

        for (int grade : grades) {
            sum += grade;
        }

        return (double) sum / grades.length;
    }

    public String getStatus() {
        if (averageGrade() >= 60) {
            return "Pass";
        } else {
            return "Fail";
        }
    }

    public static void main(String[] args) {
        Student s = new Student(
                "ლიკა",
                new int[]{80, 95, 100}
        );

        System.out.println("Average: " + s.averageGrade());
        System.out.println("Status: " + s.getStatus());
    }
}
