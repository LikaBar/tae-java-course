/** @author Lika Barnabishvili */
package homework5;

public class VowelCounter {
    public static int countVowels(String s){
        int count = 0;
        s = s.toLowerCase();
         for (int i = 0; i < s.length(); i++) {
             String ch = s.substring(i, i + 1);

             switch (ch){
                 case "a":
                 case "e":
                 case "i":
                 case "o":
                 case "u":
                     count++;
                     break;
             }

    }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countVowels("Lika"));
    }

}
