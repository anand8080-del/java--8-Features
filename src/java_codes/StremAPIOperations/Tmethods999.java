package java_codes.StremAPIOperations;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Tmethods999 {

	public static void main(String[] args) {
		
		List<String> list = List.of("anand","samadhan","teja");
		
		Map<Integer,String> mp =list.stream()
		.collect(Collectors.toMap((i) -> (i.length()), (s)-> (s)));
		
		System.out.println(mp);
		System.out.println("**********************************");
		
		// USING METHOD REFFERANCE
		
		List<String> list1 = List.of("anand","samadhan","geetaa");
		Map<Integer,String> map=list1.stream()
		.collect(Collectors.toMap(String::length, String::new));
		
		System.out.println(map);
		
		// merge function of toMap();
		
		System.out.println("******************************************************");
		
		Map<Integer,String> abb = List.of("Anand","Tejas","Anand","Samadhan")
				.stream()
				.collect(Collectors.toMap( String::length, String::new, 
						(first,second) -> (first)));
		
		System.out.println(abb);
		

	}

}
