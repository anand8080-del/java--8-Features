package java_codes.StremAPIOperations;

import java.util.Arrays;
import java.util.List;

public class Examples1 {

	public static void main(String[] args) {
	
		List<String> list1 = Arrays.asList("anand","Anuuu");
		List<String> list2 = Arrays.asList("anand","Anuuu");
		List<String> list3 = Arrays.asList("anand","Anuuu");
		List<String> list4 = Arrays.asList("anand","Anuuu");
		
		List<List<String>> list5 = Arrays.asList(list1,list2);
		
		
		List<List<String>> list6 = Arrays.asList(list3,list4);
		List<String> list7 = Arrays.asList("anand","Anuuu");
		List<String> list8 = Arrays.asList("anand","Anuuu");
		
		List<List<String>> list9 = Arrays.asList(list7,list8);
		
		List<String> list11 = Arrays.asList("anand","Anuuu");
		List<String> list12 = Arrays.asList("anand","Anuuu");
		
		List<List<String>> list13 = Arrays.asList(list11,list12);
		//List<List<List<String>>> listt = Arrays.asList(list5,list6,list9);
		List<String> list15 = Arrays.asList("anand","Anuuu");
		List<String> list14 = Arrays.asList("anand","Anuuu");
		
		List<List<String>> list16 = Arrays.asList(list15,list14);
		
		Integer listt1 = Arrays.asList(list5,list6,list9,list13,list16)
				.stream()
				.flatMap((s) -> (s.stream()))
				.flatMap((s) -> (s.stream()))
				.map((i) -> {return i.length();})
				.reduce(0, (s1,s2) -> (s1+s2));
		
		System.out.println(listt1);
		
		
		
		

	}

}
