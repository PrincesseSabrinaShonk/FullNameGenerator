package com.pluralsight;

import java.util.Scanner;

public class FullNameApplication {
    public static void main(String[] args) {
        // Create Scanner for user input
        Scanner scanner = new Scanner(System.in);

        // Prompt user for name parts
        System.out.println("Please enter your name");

        System.out.print("First name: ");
        String firstName = scanner.nextLine().trim();

        System.out.print("Middle name: ");
        String middleName = scanner.nextLine().trim();

        System.out.print("Last name: ");
        String lastName = scanner.nextLine().trim();

        System.out.print("Suffix: ");
        String suffix = scanner.nextLine().trim();


        // Build the full name
        String fullName = firstName;

        // Add middle name if provided
        if (!middleName.isEmpty()) {
            fullName = fullName + " " + middleName;
        }

        // Add last name
        fullName = fullName + " " + lastName;

        // Add suffix with comma if provided
        if (!suffix.isEmpty()) {
            fullName = fullName + ", " + suffix;
        }

        // Display the full name
        System.out.println("\nFull name: " + fullName);


    }
}

// Display the result
// first name, last name
// first name, middle name, last name
// for name, last name, suffix
// first name, middle name, last name, suffix
// boolean hasMiddleName = !middleName.isEmpty();
// boolean hasMiddleName = (middleName.length() != 0);

