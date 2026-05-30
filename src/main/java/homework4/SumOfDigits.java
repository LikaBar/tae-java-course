/** @author Lika Barnabishvili */
package homework4;

public class SumOfDigits {
    public static void main(String[] args) {
        int year = 2001;
        int sum = 0;

        while (year > 0){
         sum += year % 10;
         year = year / 10;

        }
        System.out.println("ციფრების ჯამი = " + sum);

    }
}
