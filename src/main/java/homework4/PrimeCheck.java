/** @author Lika Barnabishvili */
package homework4;

public class PrimeCheck {
    public static void main(String[] args) {
       int age = 25;
       boolean isPrime = true;

       for (int i = 2; i <= age/2; i++ ){
           if (age % i == 0){
               isPrime = false;
               break;
           }
       }
       if (isPrime && age > 1) {
           System.out.println(age + " არის მარტივი რიცხვი");
       }
       else {
           System.out.println(age + " არ არის მარტივი რიცხვი");
       }
    }
}
