package com.deep.day2;

import java.util.Scanner;

public class palindrome {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int n = sc.nextInt();

        int original = n;
        int reversed = 0;

        while (n != 0) {
            reversed = reversed * 10 + (n % 10);
            n /= 10;
        }

        System.out.println("Original: " + original);
        System.out.println("Reversed: " + reversed);

        if (original == reversed) {
            System.out.println("It is a Palindrome");
        } else {
            System.out.println("It is not a Palindrome");
        }

        sc.close();
    }
}