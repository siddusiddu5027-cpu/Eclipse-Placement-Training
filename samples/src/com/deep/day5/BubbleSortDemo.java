package com.deep.day5;

public class BubbleSortDemo {
public static void main(String[] args) {
	
	int arr[] = {22,76,84,43,77,33};
	for(int i=0; i< arr.length-1; i++) {
		for(int j=0; j< arr.length-1-i; j++) {
			if(arr[j] > arr[j+1]) {
				int temp = arr[j];
				arr[j] = arr[j+1];
				arr[j+1] = temp;
			}
		}
	}
	System.out.print("Sorted Array: ");
	for(int v : arr)
		System.out.print(v + " ");
}

}