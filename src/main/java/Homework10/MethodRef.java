/** @author Lika Barnabishvili */

package Homework10;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
public class MethodRef {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("nika", "ana", "gio");

        names.forEach(System.out::println);

        List<String> upper = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println(upper);

        List<String> numbers = Arrays.asList("1", "2", "3");

        List<Integer> ints = numbers.stream()
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        System.out.println(ints);
    }
}
