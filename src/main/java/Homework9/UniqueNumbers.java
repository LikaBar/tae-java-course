/** @author Lika Barnabishvili */
package Homework9;

import java.util.HashSet;

public class UniqueNumbers {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 5, 1, 2};

        HashSet<Integer> numbers = new HashSet<>();

        for (int num : arr) {
            numbers.add(num);
        }

        System.out.println("Unique: " + numbers);
        System.out.println("Size: " + numbers.size());

        System.out.println("Contains 3? " + numbers.contains(3));
        System.out.println("Contains 10? " + numbers.contains(10));

    }
}
