package com.practice.javapractice.test;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class ConcurrentModificationExample {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();
        map.put("1", "One");
        map.put("2", "Two");
        map.put("3", "Three");

        // Getting an iterator
        Iterator<Map.Entry<String, String>> iterator = map.entrySet().iterator();

        while (iterator.hasNext()) {
            Map.Entry<String, String> entry = iterator.next();
            System.out.println("Processing: " + entry);

            // Modifying the map while iterating
            if (entry.getKey() == "2") {
                map.put("4", "Four"); // This will cause ConcurrentModificationException
            }
        }
    }
}

