package com.deep.day3;

import java.util.Arrays;

public class Array {

	public static void main(String[] args) {
		int[] intArr = new int[3];
		intArr[0] = 100;
		intArr[1] = 200;
		intArr[2] = 300;

		System.out.println(Arrays.toString(intArr)); 
		
		for(int i=0; i<3; i++) {
			System.out.println(intArr[i]);
		}
		
		for(int i = 0; i<intArr.length; i++) { 
			System.out.println(intArr[i]);
		}
		
		int[] intArr2 = {222, 333, 444};
		
		System.out.println(Arrays.toString(intArr2)); 
		
		for(int i : intArr2) {
			System.out.println(i);
		}
		
	}

}