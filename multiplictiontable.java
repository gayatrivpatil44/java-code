package com.Java.expriment6;

import java.util.Scanner;   // ✅ Correct position

  class MultiplicationTable {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Taking input from user
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        // Multiplication Table
        System.out.println("\nMultiplication Table of " + number + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }

        // Square of number
        int square = number * number;
        System.out.println("\nSquare of " + number + " = " + square);

        sc.close();
    }
}