/** @author Lika Barnabishvili */
package Homework10;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.Arrays;
public class GroupByLength {
    public static void main(String[] args) {

        List<String> words = Arrays.asList("a", "bb", "cc", "ddd", "ee", "fff");

        Map<Integer, List<String>> result = words.stream()
                .collect(Collectors.groupingBy(String::length));

        System.out.println(result);
    }
}
