/** @author Lika Barnabishvili */
package Homework9;
import java.util.ArrayList;
import java.util.List;

public class ListUtilities {
    public static <T> void printList(List<T> list) {
        for (T item : list) {
            System.out.println(item);
        }
    }

    public static <T> T getFirst(List<T> list) {
        return list.get(0);
    }

    public static void main(String[] args) {

        List<String> names = new ArrayList<>();
        names.add("Lika");
        names.add("Keto");
        names.add("Sandro");

        List<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(15);
        numbers.add(25);

        System.out.println("String List:");
        printList(names);
        System.out.println("First: " + getFirst(names));

        System.out.println();

        System.out.println("Integer List:");
        printList(numbers);
        System.out.println("First: " + getFirst(numbers));
    }
}
