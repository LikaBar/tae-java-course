/** @author Lika Barnabishvili */
package homework4;

public class PatternPrinter {
    public static void main(String[] args) {
        String name = "Lika";
        for (int i = 1; i <= name.length(); i++)
        {for (int j = 1; j <= i; j++) {
                System.out.println("*");
            }
            System.out.println();

        }

    }
}

