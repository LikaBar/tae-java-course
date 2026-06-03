/** @author Lika Barnabishvili */
package homework5;

public class NumberClassifier {
    public static String numberClassify(int n) {
        if (n > 0)
        {
            return "Positive";}


        else if (n < 0) {
            return "Negative";
        } else {
            return "Zero";
        }
    }

        public static String NumberClassify(double n){
        String base;
        if (n > 0){
            base = "Positive";
        } else if (n < 0) {
            return "Negative";

        }
        else {
            base = "Zero";
        }
        if (n % 1 == 0){
            return base + ". Whole double";

        }
        else {
            return base + ". decimal";
        }

        }

    public static void main(String[] args) {
        System.out.println(NumberClassify(-5));
        System.out.println(NumberClassify(3.4));
        System.out.println(NumberClassify(80));
        System.out.println(NumberClassify(-0.5));
    }
}
