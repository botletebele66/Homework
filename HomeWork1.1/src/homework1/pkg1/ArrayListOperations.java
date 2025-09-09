/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package homework1.pkg1;

import java.util.ArrayList;

public class ArrayListOperations {
    public static void main(String[] args) {
        // 1. Create ArrayList, add names and display
        ArrayList<String> students = new ArrayList<>();
        students.add("Alice");
        students.add("Bob");
        students.add("Charlie");
        students.add("Diana");
        students.add("Eva");
        
        System.out.println("Student names:");
        for (String student : students) {
            System.out.println(student);
        }
        
        // 2. Insert "Tom" at index 2 and remove element at index 1
        students.add(2, "Tom");
        students.remove(1);
        
        System.out.println("Updated list: " + students);
    }
}
