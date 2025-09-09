/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package homework1.pkg1;

import java.util.Arrays;

public class ArraysUtility {
    public static void main(String[] args) {
        // 1. Sort and display array
        int[] arr1 = {10, 2, 45, 7, 30};
        Arrays.sort(arr1);
        System.out.println("Sorted array: " + Arrays.toString(arr1));
        
        // 2. Search for number 30
        int[] arr2 = {5, 10, 20, 30, 40};
        int index = Arrays.binarySearch(arr2, 30);
        System.out.println("Index of 30: " + index);
    }
}