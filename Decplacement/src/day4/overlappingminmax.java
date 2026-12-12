package day4;

public class overlappingminmax {

	public static void main(String[] args) {
		int[] a= {9,11};
		int[] b= {10,12};
		
		if(a[1]>b[0] && b[1]>=a[0]) {
			int start=Math.min(a[0],b[0]);
			int end=Math.max(a[1],b[1]);
			System.out.println(start+" "+end);
		}
		else {
			System.out.println("No overlap");
		}

	}

}
