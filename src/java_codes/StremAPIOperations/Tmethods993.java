package java_codes.StremAPIOperations;
                         // rangeClosed and range in details

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class Tmethods993 {

	public static void main(String[] args) {
		
		// Print 1 to 10 numbers using a rangeclosed
		
//               IntStream.rangeClosed(1, 10)
//               .forEach(System.out::println);
		
		// calculate even numbers in 1 to 100
		
//		IntStream.rangeClosed(1, 100)
//		.filter((i) -> (i%2==0))
//		.forEach(System.out::println);
		
		//Print the missing numbers in list
		
		List<Integer> list = Arrays.asList(1,2,3,7,8,12);
		
		IntStream.rangeClosed(1, 12)
		.forEach((i) -> {
			if(!list.contains(i))
			{
				System.out.println(i);
			}
		});
		
		//find the unique elements in word Welcoomee -> Wlc
		
	     
		
	    
		
		
		
		
		
		
		
	}

}
