package java_codes.StremAPIOperations;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

class MaxNum implements Collector<Integer,int[],Integer>

{

	@Override
	public Supplier<int[]> supplier() {
		
		return () ->(new int[] {Integer.MIN_VALUE});
	}

	@Override
	public BiConsumer<int[], Integer> accumulator() {
		
		return (arr,i) -> arr[0] =Math.max(arr[0], i);
		
	}

	@Override
	public BinaryOperator<int[]> combiner() {
		
		return (a,b) -> {
			
			a[0]= Math.max(a[0], b[0]);
			return a;
		};
	}

	@Override
	public Function<int[], Integer> finisher() {
	
		return arr -> arr[0];
	}

	@Override
	public Set<Characteristics> characteristics() {
		
		return EnumSet.noneOf(Characteristics.class);
	}
	
}

public class Tmethods998 {

	public static void main(String[] args) {
		
		List<Integer> list = List.of(10,20,30);
		int sum =list.stream().collect(new MaxNum());
		
		System.out.println(sum);
	}

}
