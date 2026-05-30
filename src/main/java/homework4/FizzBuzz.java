package homework4;

public class FizzBuzz {
    public static void main(String[] args) {
        for (int i = 15;i <= 45;i++){
            if (i % 15 == 0) System.out.println("FizzBuzz");
            else if (i % 3 == 0) System.out.println("Fizz");
            else if (i % 5 == 0) System.out.println("Buzz");
            else System.out.println(i);
        }
    }
}
