
package com.bookingapp;

import java.util.Scanner;
import com.bookingapp.models.User;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the Booking System");
        System.out.println("Enter 1 to Login or 2 to Register:");
        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        if (choice == 1) {
            System.out.println("Login feature under construction.");
        } else if (choice == 2) {
            System.out.println("Register feature under construction.");
        } else {
            System.out.println("Invalid choice.");
        }
    }
}
