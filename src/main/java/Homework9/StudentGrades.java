/** @author Lika Barnabishvili */
package Homework9;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class StudentGrades {
    static HashMap<String, List<Integer>> students = new HashMap<>();

    public static double averageFor(String name) {

        List<Integer> grades = students.get(name);

        int sum = 0;

        for (int grade : grades) {
            sum += grade;
        }

        return (double) sum / grades.size();
    }

    public static void main(String[] args) {

        List<Integer> Lika = new ArrayList<>();
        Lika.add(85);
        Lika.add(92);
        Lika.add(78);
        Lika.add(90);

        List<Integer> Beka = new ArrayList<>();
        Beka.add(70);
        Beka.add(65);
        Beka.add(80);
        Beka.add(75);

        List<Integer> Anna = new ArrayList<>();
        Anna.add(95);
        Anna.add(98);
        Anna.add(92);
        Anna.add(100);

        students.put("Lika", Lika);
        students.put("Beka", Beka);
        students.put("Anna", Anna);

        for (String name : students.keySet()) {
            System.out.printf(
                    "%s: %s avg=%.2f%n",
                    name,
                    students.get(name),
                    averageFor(name)
            );
        }
    }
}
