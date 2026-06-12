package collections;

import java.util.HashMap;

public class Hashmap {
    public static void main(String[] args) {

        HashMap<String, String> livingbeing = new HashMap<>();

        livingbeing.put("Tree", "NeemTree");
        livingbeing.put("Bird", "Parrot");
        livingbeing.put("Animal", "Lion");

        System.out.println("HashMap elements:");
        System.out.println(livingbeing);
    }
}