package com.deep.day3;

public class Arraysumaverage {

	public static void main(String[] args) {
		int[] scores = {10, 20, 30, 40, 60, 70};
		int sum = 0;
		for (int score : scores) {
			sum += score;
		}
		double average = (double) sum / scores.length;
		System.out.println("sum = " + sum);
		System.out.printf("Average = %2f%n", average);
		System.out.printf("Average = %f %n", average);
		System.out.printf("Average = %.2f%n", average);
		

	}

}
