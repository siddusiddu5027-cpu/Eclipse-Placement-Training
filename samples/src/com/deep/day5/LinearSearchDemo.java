package com.deep.day5;

public class LinearSearchDemo {

	public static void main(String[] args) {
		int[] arr = {23,45,12,67,8,34};
		int target = 67;
		int foundIndex = -1;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == target) {
				foundIndex = i;
				break;
			}
	
		}
		System.out.println(foundIndex != -1 ? "Found at Index" + foundIndex : "Not Found... Roll Again");
	}

}
