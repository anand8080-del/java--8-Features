package java_codes.StremAPIOperations;

import java.util.List;

public class Tmethods9 {

	public static void main(String[] args) {
		
		List<Integer> list1 = List.of(10,20,30,40,50,60,70,80,90,100);
		
		int sum=list1.stream()
		.reduce(0, (a,b) -> (a+b));
		
		System.out.println(sum);
		
		int mult= list1.stream()
		.reduce(1,(c,d) ->(c*d) );
		
		System.out.println(mult);
		
		
		List<Integer> xx = List.of(10,20,30,40,50,60,70,80);
		
		int sum11 = xx.stream()
		.reduce(Integer::max).get();
		
		System.out.println(sum11);
		
		
		
		
				

	}

}
