package day3;
import java.util.*;
import java.util.HashMap;
import java.util.Map;
public class Demo {

	public static void main(String[] args) {
//		int[] nums = {1,2,1,3,2,1};
//		Map<Integer, Integer> map = new HashMap<>();
//		for (int num: nums) {
//			if (map.containsKey(num)) {
//				map.put(num,  map.get(num) + 1);
//			} else {
//				map.put(num,  1);
//			}
//		}
//		System.out.println(map);
		
      	
//	    int[] nums = {1,2,1,3,2,4};
//		Set<Integer>set = new HashSet<>();
//		for (int num : nums)
//			set.add(num);
//		System.out.println(set);
		
		
//		int[] arr= {2,4,6,8,10};
//		int sum = 0;
//		for(int num: arr) {
//			sum = sum + num;
//			System.out.print(sum+" ");
//		}
		
		int[] arr = {2, 4, 6, 8, 10};
		HashSet<Integer>set = new HashSet<>();
		for (int num : arr) {
		    set.add(num);
		}
		int sum = 0;
		for (int num : arr) {
		    sum += num;
		    System.out.print(sum + " ");
		}
	}

}
	
		

		
		


		
	