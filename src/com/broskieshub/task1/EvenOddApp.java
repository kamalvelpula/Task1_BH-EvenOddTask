package com.broskieshub.task1;

import java.util.Scanner;

/**
 * Task 1: Find Even or Odd Number
 * Objective:
 *  - Ask the user to enter an integer
 *  - Check if it is even or odd using modulus operator
 *  - Display the result
 */
public class EvenOddApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        // Read integer input
        int n = sc.nextInt();

        // Check even or odd using modulus operator
        if (n % 2 == 0) {
            System.out.println(n + " is EVEN.");
        } else {
            System.out.println(n + " is ODD.");
        }
    }
}