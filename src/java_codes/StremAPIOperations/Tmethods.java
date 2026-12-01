package java_codes.StremAPIOperations;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Tmethods {

	public static void main(String[] args) {
		
		List<String> A1 = Arrays.asList("Anand","Anuradha","ohh","low");
		
		boolean result =A1.stream().allMatch((i) -> {return i.length()>4;});
		System.out.println(result);
		
		// all match is the ternary method in java 
		// allmatch works like a And operator
		
		
		ArrayList<Integer> list1 = new ArrayList<Integer>();
		list1.add(10);
		list1.add(20);
		list1.add(22);
		list1.add(4);
		list1.add(55);
		
		//list1.stream().allMatch((i) -> {return i>10;});
		
		boolean result1 =list1.stream().map((i) -> {return i.toString();}).anyMatch((i) -> {return i.length()>1;} );
		System.out.println(result1);
		
		//anymatch works like a local OR
		
		
		
		//3) sorted();
		
		List<Integer> kk = Arrays.asList(10,20,5,4,80,9,70,60,45,00,2,6,55);
		
		kk.stream().sorted().forEach((l) -> {System.out.println(l);});
		
		System.out.println("************");
		
		
		
		kk.stream().sorted((i,j) -> {return Integer.compare(j,i);}).forEach((n) -> {System.out.println(n);});
		
		//kk.stream().sorted((i,j) -> {return Integer.compare(i,j);}).forEach((n) -> {System.out.println(n);});

		// first logic for the assending order and second logic for the decending order
		
		
		
		

	}

}
