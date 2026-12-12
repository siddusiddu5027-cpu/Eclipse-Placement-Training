package day3;
import java.util.*;
import java.util.Set;

public class Sets {

	public static void main(String[] args) {
		HashSet<Integer> hs = new HashSet<>();

      	
        hs.add(1);
        hs.add(2);
        hs.add(1);

        System.out.println("HashSet Size: " + hs.size());
        System.out.println("Elements in HashSet: " + hs);

	}

}
