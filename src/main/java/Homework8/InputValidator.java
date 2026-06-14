/** @author Lika Barnabishvili */
package Homework8;

public class InputValidator {
    public static int processAge(String input)
            throws NumberFormatException, IllegalArgumentException {

        int age = Integer.parseInt(input);

        if (age < 0) {
            throw new IllegalArgumentException("ასაკი არ შეიძლება იყოს უარყოფითი");
        }

        return age * 12;
    }

    public static void main(String[] args) {

        String[] tests = {"20", "-3", "abc"};

        for (String test : tests) {
            try {
                int months = processAge(test);
                System.out.println("ასაკი თვეებში: " + months);

            } catch (NumberFormatException e) {
                System.out.println("არასწორი რიცხვი: " + test);

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
