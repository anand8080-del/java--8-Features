package java_codes.StremAPIOperations;

import java.util.Arrays;
import java.util.List;

public class Tmethods991 {

	public static void main(String[] args) {
		
//	List<List<Integer>> num = Arrays.asList(
//				
//				Arrays.asList(10,20,30,40),
//				Arrays.asList(11,22,33,44),
//				Arrays.asList(10,55,56544,875)
//				);
//		num.stream()
//		.flatMap((i) -> (i.stream()))
//		.forEach((j) -> {System.out.println(j);});
		
		List<Integer> num = List.of(10,20,30);
		List<Integer> num1 = List.of(11,12,13);
		
		
		List<List<Integer>> num4 = List.of(num,num1);
		List<Integer> num3 = List.of(21,23,25);
		List<Integer> num5 = List.of(22,66,55);
		
		List<List<Integer>> num6 = List.of(num3,num5);
		
		
		List<List<List<Integer>>> num7 = List.of(num4,num6);
		
		List<Integer> an = List.of(11,22,33,44,55);
		List<Integer> an1 = List.of(14,15,16,17);
		
		List<List<Integer>> an2 = List.of(an,an1);
		
		List<Integer> an3 = List.of(14,15,16);
		List<Integer> an4 = List.of(7,8,9);
		
		List<List<Integer>> an5 = List.of(an3,an4);
		
		List<List<List<Integer>>> an6 = List.of(an2,an5);
		
		List<List<List<List<Integer>>>> an7 = List.of(num7,an6);
		
		System.out.println(an7);
		
		an7.stream()
		.flatMap((i) -> (i.stream()))
		.flatMap((j) -> (j.stream()))
		.flatMap((k) -> (k.stream()))
		.forEach(System.out::println);
		
		
	}

}
