/** @author Lika Barnabishvili */
package Homework10;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapStream {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Ana", "Beka", "Aleksandre");

        // 1) UPPERCASE
        List<String> upper = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        // 2) lengths
        List<Integer> lengths = names.stream()
                .map(String::length)
                .collect(Collectors.toList());

        System.out.println(upper);
        System.out.println(lengths);
    }
}
