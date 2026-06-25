package Homework9;
import java.util.ArrayList;

public class NamesList {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();

        names.add("Lika");
        names.add("Nata");
        names.add("Aleksandre");
        names.add("Natia");
        names.add("Keto");

        System.out.println("size: " + names.size() );
        System.out.println("size: " + names.get(0));
        System.out.println("size: " + names.get(names.size()-1));

        names.remove(2);
        System.out.println("Contains Anna? " + names.contains("Anna"));

        for (String name : names) {
            System.out.println(name);
        }
    }

}
