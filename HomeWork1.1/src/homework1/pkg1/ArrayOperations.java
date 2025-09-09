/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package homework1.pkg1;

import java.util.Arrays;

public class ArrayOperations {
    public static void main(String[] args) {
        // 1. Compare two arrays
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {1, 2, 3};
        boolean areEqual = Arrays.equals(arr1, arr2);
        System.out.println("Arrays are equal: " + areEqual);
        
        // 2. Fill array with value 7
        int[] arr3 = new int[5];
        Arrays.fill(arr3, 7);
        System.out.println("Filled array: " + Arrays.toString(arr3));
    }
}
