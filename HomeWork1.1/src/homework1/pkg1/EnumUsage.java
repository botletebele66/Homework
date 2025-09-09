/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package homework1.pkg1;

public class EnumUsage {
    // 1. Day enum
    enum Day {
        MONDAY, TUESDAY, WEDNESDAY
    }
    
    // 2. Level enum
    enum Level {
        LOW, MEDIUM, HIGH
    }
    
    public static void main(String[] args) {
        // Print Day constants with ordinal values
        System.out.println("Days with ordinal values:");
        for (Day day : Day.values()) {
            System.out.println(day + ": " + day.ordinal());
        }
        
        // Use valueOf() and compareTo()
        Level highLevel = Level.valueOf("HIGH");
        Level mediumLevel = Level.MEDIUM;
        int comparison = highLevel.compareTo(mediumLevel);
        System.out.println("HIGH compared to MEDIUM: " + comparison);
    }
}