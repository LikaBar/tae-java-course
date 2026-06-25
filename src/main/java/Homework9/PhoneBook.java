/** @author Lika Barnabishvili */
package Homework9;

import java.util.HashMap;

public class PhoneBook{
    public static String findPhone(HashMap<String, String> phoneBook, String name) {
        if (phoneBook.containsKey(name)) {
            return phoneBook.get(name);
        }
        return "არ მოიძებნა";
    }

    public static void main(String[] args) {

        HashMap<String, String> phoneBook = new HashMap<>();


        phoneBook.put("Lika", "574010100");
        phoneBook.put("Nata", "595511049");
        phoneBook.put("Keto", "555740100");
        phoneBook.put("Luka", "555552803");


        System.out.println("Lika -> " + findPhone(phoneBook, "Lika"));
        System.out.println("Eka -> " + findPhone(phoneBook, "Eka"));


        System.out.println("\nPhone Book:");
        for (String name : phoneBook.keySet()) {
            System.out.println(name + " -> " + phoneBook.get(name));
        }
    }
}