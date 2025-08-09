package com.example.demo.JavaConcepts.WorkingWithStringOrArray;

import java.util.Arrays;

public class ArrayPractice {
    
    public static void main(String[] args) {
        // Varargs sum method examples
        System.out.println("=== Sum Examples ===");
        System.out.println(sum(new int[]{1, 2, 3}));
        System.out.println(sum(2, 3));
        System.out.println(sum(0));
        System.out.println(sum(2, -8, -9, 0));
        System.out.println(sum(2, 8, 0, 9, 6));
        System.out.println(sum(-1));
        
        // Count occurrences example
        System.out.println("\n=== Count Occurrences ===");
        countOccurrences();
        
        // Find min/max example
        System.out.println("\n=== Min/Max Example ===");
        findMinMax();
        
        // Separate even/odd example
        System.out.println("\n=== Separate Even/Odd ===");
        separateEvenOdd();
        
        // 2D array examples
        System.out.println("\n=== 2D Array Examples ===");
        twoDArrayExamples();
    }
    
    // Method to sum numbers using varargs
    public static int sum(int... numbers) {
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
        return sum;
    }
    
    // Method to count occurrences of a number in array
    public static void countOccurrences() {
        int[] arr = {1, 2, 3, 7, 9, 8, 7, 6, 5, 3, 2, 1};
        int num = 3;
        int count = 0;
        
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == num) {
                count++;
            }
        }
        System.out.println("Number " + num + " appears " + count + " times");
    }
    
    // Method to find min and max in array
    public static void findMinMax() {
        int[] array = {2, 5, 7, 9, 10, 70, 90, 890, -9};
        int max = array[0];
        int min = array[0];
        
        for (int i = 0; i < array.length; i++) {
            max = (max > array[i]) ? max : array[i];
            min = (min < array[i]) ? min : array[i];
        }
        System.out.println("Max is: " + max);
        System.out.println("Min is: " + min);
    }
    
    // Method to separate even and odd numbers
    public static void separateEvenOdd() {
        int[] array1 = {2, 5, 6, 9, 1, 4, 4, 6};
        int[] temp = new int[array1.length];
        int evenIndex = 0;
        int oddIndex = array1.length - 1;
        
        // Place evens at beginning, odds at end
        for (int i = 0; i < array1.length; i++) {
            if (array1[i] % 2 == 0) {
                temp[evenIndex] = array1[i];
                evenIndex++;
            } else {
                temp[oddIndex] = array1[i];
                oddIndex--;
            }
        }
        
        System.out.println("Original: " + Arrays.toString(array1));
        System.out.println("Separated: " + Arrays.toString(temp));
    }
    
    // Method for 2D array examples
    public static void twoDArrayExamples() {
        // Example 1: Regular 2D array
        int[][] array = new int[2][2];
        array[0][0] = 1;
        array[0][1] = 2;
        array[1][0] = 3;
        array[1][1] = 4;
        int[][] array1 = new int[][]{{1, 2, 3}, {2, 8}, {9}};
        
        System.out.println("Jagged array elements:");
        for (int i = 0; i < array1.length; i++) {
            for (int j = 0; j < array1[i].length; j++) {
                System.out.print(array1[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Using Arrays.deepToString: " + Arrays.deepToString(array1));
        
        System.out.println("\nRegular 2D array:");
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Using Arrays.deepToString: " + Arrays.deepToString(array));
    }
}