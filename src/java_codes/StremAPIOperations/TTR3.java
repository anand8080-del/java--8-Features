package java_codes.StremAPIOperations;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TTR3 {

	public static void main(String[] args) {
		
		List<String> s1 = List.of("Anand");
		s1.stream()
		.map((i) -> {return new StringBuffer(i).reverse();})
		.forEach((i) ->{System.out.println(i);});
		System.out.println("******************************************************");
		
		List<String> an1 = Arrays.asList("Anand","Pune","Maharashtra","India");
		
		boolean res=an1.stream()
		.allMatch((i) ->{return i.length()>5;});
		
		boolean res1 = an1.stream()
				.anyMatch((i) ->{return i.length()>5;});
		
		boolean res3 =an1.stream()
				.noneMatch((i) -> {return i.contains("Anand");});
		System.out.println(res);
		System.out.println(res1);
		System.out.println(res3);
	
	}

}
