package com.example.demo.JavaConcepts.WorkingWithStringOrArray;

import java.util.LinkedList;
import java.util.Objects;

public class ArrayMerger {
    public static void main(String[] args) {
        String[] arr1 = {"AA", "ggg", "high", "ours", "2a", "710aa"};
        String[] arr2 = {"AAad", "ggg", "high", "ours", "mop", "710aa", "de20"};
        String concatenated = String.join(" ", arr1) + " " + String.join(" ", arr2);
        System.out.println("Concatenated array: " + concatenated);
        LinkedList<String> mergedList = new LinkedList<>();
        for (String element : arr2) {
            mergedList.add(element);
        }
        for (String element : arr1) {
            mergedList.add(element);
        }

        for (int i = 0; i < mergedList.size() - 1; i++) {
            if (Objects.equals(mergedList.get(i), mergedList.get(i + 1))) {
                mergedList.remove(i);
                i--; 
            }
        }
        System.out.println("Final array after removing duplicates: " + mergedList);
    }
}