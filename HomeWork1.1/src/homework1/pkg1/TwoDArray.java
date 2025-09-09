/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package homework1.pkg1;

public class TwoDArray {
    public static void main(String[] args) {
        // 1. Declare 3×4 array and print dimensions
        int[][] array = new int[3][4];
        System.out.println("Number of rows: " + array.length);
        System.out.println("Number of columns: " + array[0].length);
        
        // 2. Loop through and print all elements
        System.out.println("Array elements:");
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }
}