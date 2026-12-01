package java_codes.jfc;

import java.util.HashSet;

public class E_hashset {

	public static void main(String[] args) {
		
		HashSet<Integer> set = new HashSet<Integer>();
		
		//duplicate elements not allow 
		//insertion order not maintain
		//random access 0(1) time complexity
		  set.add(10);
		  set.add(20);
		  set.add(10);
		  set.add(20);
		  set.add(30);
		  set.add(null);
		  set.add(null);
		  
		  System.out.println(set);
              
	}

}
