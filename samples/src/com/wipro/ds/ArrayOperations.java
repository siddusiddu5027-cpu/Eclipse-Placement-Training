package com.wipro.ds;

import java.util.Arrays;

public class ArrayOperations {

	public static void main(String[] args) {
		int[] arr1 = { 10, 20, 30, 40 };
		int position = 2;
		int value = 25;

		int[] newArr1 = new int[arr1.length + 1];

		for (int i = 0; i < position; i++) {
			newArr1[i] = arr1[i];
		}

		newArr1[position] = value;
		for (int i = position; i < arr1.length; i++) {
			newArr1[i + 1] = arr1[i];
		}

		System.out.println(Arrays.toString(newArr1));

		int[] newArr2 = new int[arr1.length - 1];
		for (int i = 0; i < position; i++) {
			newArr2[i] = arr1[i];
		}
		for (int i = position; i < arr1.length - 1; i++) {
			newArr2[i] = arr1[i + 1];
		}
		System.out.println(Arrays.toString(newArr2));

		int[] arr3 = { 10, 20, 30, 40, 50 };
		int first = arr3[0];
		for (int i = 0; i < arr3.length - 1; i++) {
			arr3[i] = arr3[i + 1];
		}
		arr3[arr3.length - 1] = first;
		System.out.println(Arrays.toString(arr3));

		int[] arr4 = { 10, 20, 30, 40, 50 };
		int last = arr4[arr4.length - 1];

		for (int i = arr4.length - 1; i > 0; i--) {
			arr4[i] = arr4[i - 1];
		}
		arr4[0] = last;
		System.out.println("4. Right Rotation: " + Arrays.toString(arr4));

		int[] arr5 = { 0, 10, 0, 20, 30 };
		int index = 0;
		for (int i = 0; i < arr5.length; i++) {
			if (arr5[i] != 0) {
				arr5[index] = arr5[i];
				index++;
			}
		}
		while (index < arr5.length) {
			arr5[index] = 0;
			index++;
		}
		System.out.println("5. Move Zerocs: " + Arrays.toString(arr5));
		
		int[] arr6 = {1,2,3,5};
		int n = 5;
		int sum = 0;
		int total = n * (n + 1) / 2;
		for(int i=0; i < arr6.length; i++) {
			sum = sum + arr6[i];
		}
		int missing = total - sum;
		System.out.println("6. Missing Number: " + missing);
		
		int[] arr7 = {1,2,4,5,6,8,9};
		int target = 10;
		System.out.println("7. Sum of Pair: ");
		for (int i = 0; i < arr7.length; i++) {
			for(int j = i + 1; j < arr7.length; j++) {
				if(arr7[i] + arr7[j] == target) {
					System.out.println(arr7[i] + " + " + arr7[j] + " = " + target);
				}
			}
		}
		int[] arr8a = {1,2,3,4,5,6};
		int[] arr8b = {6,7,8,9,0};
		int[] merged = new int[arr8a.length + arr8b.length];
		for(int i = 0; i < arr8a.length; i++) {
			merged[i] = arr8a[i];
		}
		for(int i = 0; i < arr8b.length; i++) {
			merged[i+arr8a.length] =  arr8b[i];
		}
		System.out.println("8. Merged Arrays: " + Arrays.toString(merged));
		
		int[] arr9 = {11,22,11,33,33,44,22,44,44,11,22};
		int uniqueIndex=1;
		for(int i=1; i<arr9.length; i++) {
			if (arr9[i] != arr9[i-1]) {
				arr9[uniqueIndex]=arr9[i];
				uniqueIndex++;
			}
		}
		System.out.println("9. Remove Dupllicates: ");
		for(int i=0; i<uniqueIndex; i++) {
			System.out.print(arr9[i] + " ");
		}
		System.out.println();
		
	}


	}


	

