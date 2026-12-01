package java_codes.StremAPIOperations;

import java.util.ArrayList;
import java.util.Arrays;

public class TTR4 {

	public static void main(String[] args) {
		
		ArrayList<Integer> a1 = new ArrayList<Integer>(Arrays.asList(10,14,10,12,30,5,4,20,50,7,82,-1,-2));
		
		a1.stream()
		.sorted()  // bydefault work like a comparable , NO any i/p parameter inside the comparable sorted
		.filter((i) -> {return i>0;})
		.forEach((s) -> {System.out.println(s);});
		
		System.out.println("_______________________________________________________________________");
		
		a1.stream()
		.sorted((i,j) -> {return Integer.compare(j, i);}) // for the comparator required two i/p parameters
		//.peek((i)->{System.out.println(i+"*********peeksElement***********");})
		.filter((i) -> {return i>0;}) 
		.distinct()                          //removes the duplicate element wnd takes unique list
		.forEach(System.out::println);
		
		
	}
}
