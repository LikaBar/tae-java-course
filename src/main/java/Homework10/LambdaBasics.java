/** @author Lika Barnabishvili */
package Homework10;

import java.util.Comparator;
import java.util.function.Predicate;

public class LambdaBasics {
    public static void main(String[] args) {
        Runnable r = () -> System.out.println("Hello Lambda");
        r.run();
        Predicate<Integer> isEven = n -> n % 2 == 0;

        System.out.println("5 is even? " + isEven.test(5));
        System.out.println("6 is even? " + isEven.test(6));
        Comparator<String> byLength = (a, b) -> a.length() - b.length();

        String s1 = "Java";
        String s2 = "Programming";

        System.out.println("Compare Java vs Programming: " + byLength.compare(s1, s2));
    }

}
