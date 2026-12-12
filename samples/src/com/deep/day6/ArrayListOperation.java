package com.deep.day6;

import java.util.ArrayList;
public class ArrayListOperation {

    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Asha");
        names.add("Bala");
        names.add("Chitra");
        System.out.println("ArrayList: " + names);
        names.add(1, "Deepa");
        System.out.println("After add(1, \"Deepa\"): " + names);
        System.out.println("Element at index 2: " + names.get(2));
        names.set(2, "Divya");
        System.out.println("After set(2, \"Divya\"): " + names);
        names.remove(1);
        System.out.println("After remove(1): " + names);
        System.out.println("Contains Asha: " + names.contains("Asha"));
        System.out.println("Size: " + names.size());
        System.out.println("Is Empty: " + names.isEmpty());
        names.remove("Chitra");
        System.out.println("After remove(\"Chitra\"): " + names);
        names.clear();
        System.out.println("After clear(): " + names);

    }

}