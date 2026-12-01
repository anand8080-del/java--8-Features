package java_codes.StremAPIOperations;

import java.util.Arrays;
import java.util.List;
                         // remove the duplicate elements
public class Tmethods992 {

	public static void main(String[] args) {
		
		List<List<Integer>> list2 = Arrays.asList(
				
				Arrays.asList(10,10,11,12,13,14),
				Arrays.asList(4,5,6,7,8,4,9)
				
				);
		
		list2.stream()
		.flatMap((i) -> (i.stream()))
		.distinct()
		.forEach(System.out::println);

	}

}
