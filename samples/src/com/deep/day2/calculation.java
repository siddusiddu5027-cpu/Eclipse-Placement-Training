package com.deep.day2;
import java.util.Scanner;

public class calculation {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Exit");

            System.out.print("Choose: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 4) {

                System.out.print("Enter two numbers: ");

                double a = sc.nextDouble();
                double b = sc.nextDouble();

                double result = 0;

                switch (choice) {

                    case 1:
                        result = a + b;
                        break;

                    case 2:
                        result = a - b;
                        break;

                    case 3:
                        result = a * b;
                        break;

                    case 4:
                        if (b != 0) {
                            result = a / b;
                        } else {
                            System.out.println("Cannot divide by zero");
                            continue;
                        }
                        break;
                }

                System.out.println("Result: " + result);

            } else if (choice != 5) {

                System.out.println("Enter a valid choice");
            }

        } while (choice != 5);

        System.out.println("Bye");

        sc.close();
    }
}