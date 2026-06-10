/** @author Lika Barnabishvili */
package homework5;

public class MultiplicationTable {
    public static void multiTable(int n){
        for (int i = 1; i <= 10; i++){
            System.out.println(n + "x" + i + "=" + (n*i));
        }
    }

    public static void main(String[] args) {
        int month = 1;
        multiTable(month);

    }
}
