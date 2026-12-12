package com.deep.day6;
import java.util.Stack;
public class Pattern132 {
	public static String find132Pattern(int[] nums) {
		Stack<Integer> stack = new Stack<>();
		int second = Integer.MIN_VALUE;
		for (int i = nums.length - 1; i >= 0; i--) {
			if (nums[i] < second) {
				return "Yes";
			}
			while (!stack.isEmpty() && nums[i] > stack.peek()) {

				second = stack.pop();
			}
			stack.push(nums[i]);
		}
		return "No";
	}
	public static void main(String[] args) {
		int[] nums1 = { 1, 2, 3, 4 };
		int[] nums2 = { 3, 1, 4, 2 };
		int[] nums3 = { -1, 3, 2, 0 };
		System.out.println(find132Pattern(nums1));
		System.out.println(find132Pattern(nums2));
		System.out.println(find132Pattern(nums3));
	}

}