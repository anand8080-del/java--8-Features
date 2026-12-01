package java_codes;

import java.util.HashSet;

public class Revision5_9_7_26_ListHashset {

	public static void main(String[] args) {
	
		HashSet<Integer> h1 = new HashSet<>();
		h1.add(10);
		h1.add(50);
		h1.add(10);   // its dont store the duplicate elements
		h1.add(null);  // only one null value stored in Hashset
		h1.add(70);
		System.out.println(h1);

	}

}
