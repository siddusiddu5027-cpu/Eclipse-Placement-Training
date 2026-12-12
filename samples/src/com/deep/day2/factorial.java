package com.deep.day2;
import java.util.Scanner;


public class factorial {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a Number: ");
		int n = sc.nextInt();
		long factorial = 1 ;
		for (int i = 2; i <= n; i++) {
			factorial *= i;
		}
		System.out.println(n + "! =" + factorial);
		sc.close();
		
	}
}