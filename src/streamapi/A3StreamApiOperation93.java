package streamapi;  ///range Closed //

import java.util.List;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

public class A3StreamApiOperation93 {

	public static void main(String[] args) {
		
		IntStream.rangeClosed(1, 20)
		.forEach(System.out::println);
		
		System.out.println("==============================================================");
		
		IntStream.range(1, 5)
		.forEach(System.out::println);
		
		System.out.println("==============================================================");
		
		long result = LongStream.rangeClosed(1, 10)
		.sorted()
		.sum();
		System.out.println(result);
		
		
		
		System.out.println("=================================================================");
		
		
		List<Integer> list = List.of(1,2,3,4,50);
		
		IntStream.rangeClosed(1, 50)
		.forEach((i) -> {
			
			if(!list.contains(i))
			{
				System.out.println(i);
			}
		});

		
		
	}

}
