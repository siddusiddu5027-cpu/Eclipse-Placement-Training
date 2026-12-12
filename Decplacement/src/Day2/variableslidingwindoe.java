package Day2;

public class variableslidingwindoe {

	public static void main(String[] args) {
		int[] nums = {2,3,1,2,4,3};
		int target = 7;
		int left = 0;
		int sum = 0;
		int min = Integer.MAX_VALUE;
		for (int right = 0; right < nums.length; right++) {
			sum = sum + nums[right];
			while (sum >= target) {
				min = Math.min(min, right - left + 1);
			}
		}

	}

}
