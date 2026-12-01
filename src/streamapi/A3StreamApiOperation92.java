package streamapi;   //Example of an FlatMap //

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class A3StreamApiOperation92 {

	public static void main(String[] args) {
		
		List<List<String>> list = new ArrayList<>(Arrays.asList(Arrays.asList("Ananad","Anuradha "),Arrays.asList("gana","appa")));

		List<String> result =list.stream()
		.flatMap((i) -> {return i.stream();})
		.collect(Collectors.toList());
		
		System.out.println(result);
		
		//Example2: Flatmap
		
		System.out.println("==========================SEPERATOR=============================");
		
		List<Integer> l1 = List.of(10,20,30,40,50,60,40,40);
		
		List<Integer> l2 = List.of(1,20,20,20);
		
		
		List<List<Integer>> list3 = List.of(l1,l2);
		
		list3.stream()
		.flatMap((i) -> {return i.stream();})
		.forEach(System.out::println);
		
		System.out.println("=========================SEPERATOR====================================");
		
		//Example 3 of flatmap
		
		
	   List<List<Integer>> list9 = new ArrayList<>(Arrays.asList(Arrays.asList(10,20,10,20,30,40,10,40,50,60),Arrays.asList(10,20,10,20,30,40,10,40,50,60,90)));

		list9.stream()
		.flatMap((i) -> {return i.stream();})
		.distinct()
		.forEach(System.out::println);
		
		
	}

}
