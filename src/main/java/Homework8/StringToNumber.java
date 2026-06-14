/** @author Lika Barnabishvili */
package Homework8;

public class StringToNumber {
    public static int parseSafe(String s) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            System.out.println("არ არის რიცხვი " + s);
            return 0;
        }
    }

    public static void main(String[] args) {
        System.out.println("parseSafe(\"40\") → " + parseSafe("42"));
        System.out.println("parseSafe(\"abc\") → " + parseSafe("abc"));
        System.out.println("parseSafe(\"\") → " + parseSafe(""));

    }
}