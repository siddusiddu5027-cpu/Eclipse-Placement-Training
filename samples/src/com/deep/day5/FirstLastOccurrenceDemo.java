package com.deep.day5;

public class FirstLastOccurrenceDemo {

    public static void main(String[] args) {
        int arr[] = {23, 70, 70, 22, 17, 38, 70, 19};
        int target = 70;
        int first = -1, last = -1;
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                if (first == -1)
                    first = i;
                last = i;
                count++;
            }
        }
        System.out.println("First occurrence: " + first);
        System.out.println("Last occurrence: " + last);
        System.out.println("Number of " + target + " in the array: " + count);
    }
}