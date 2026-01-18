package com.yurii.pavlenko;

/**
 * Task_27_App: Time-based Greeting System.
 * Demonstrates multi-branch conditional logic (if-else if-else)
 * to provide appropriate greetings based on the hour of the day.
 */
public class Task_27_App {
    public static void main(String[] args) {
        // Initialize the current hour as per task requirements
        int currentHour = 20;

        // Multi-branch logic to determine the greeting
        if (currentHour < 12) {
            // Morning greeting for hours 0-11
            System.out.println("Good morning!");
        } else if (currentHour <= 18) {
            // Afternoon greeting for hours 12-18
            System.out.println("Good afternoon!");
        } else {
            // Evening greeting for all other cases (19-23)
            System.out.println("Good evening!");
        }
    }
}