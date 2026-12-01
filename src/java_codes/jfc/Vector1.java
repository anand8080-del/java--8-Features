package java_codes.jfc;

import java.util.List;
import java.util.Vector;

public class Vector1 {

	public static void main(String[] args) {
		
		List<Integer> list = List.of(10,30,40,50,60,70,850);
		
		Vector<Integer> v1 = new Vector<Integer>();
	     v1.add(10);
	     v1.add(30);
		
	     v1.addAll(list);
		
		 v1.remove(0);
		
		 v1.remove(Integer.valueOf(50));
		
		 System.out.println(v1);
	
		 list.indexOf(v1);
		
		 System.out.println(v1);  
		
		 // if value is present then returns 0 nad not present then its return -1

		 System.out.println(v1.indexOf(20));
		
		 System.out.println(v1.lastIndexOf(20));
		
		
		
		

	}

}
