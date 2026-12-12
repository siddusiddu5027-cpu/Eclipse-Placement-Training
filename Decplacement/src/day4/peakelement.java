package day4;
public class peakelement {
	public static void main(String[] args) {
		int[] arr = { 10, 20, 50, 30, 10, 60, 40};
		for (int i = 1; i < arr.length - 1; i++) {
			if (arr[i] > arr[i - 1] && arr[i] > arr[i + 1]) {
				System.out.println("Peak:" + arr[i]);
			}
		}				
	}
}
