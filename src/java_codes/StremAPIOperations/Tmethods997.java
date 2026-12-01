package java_codes.StremAPIOperations;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

class StringCollector implements Collector<String,StringBuffer,String>
{

	@Override
	public Supplier<StringBuffer> supplier() {
		
		return StringBuffer::new;
	}

	@Override
	public BiConsumer<StringBuffer, String> accumulator() {
		
		return ((sb,s) -> sb.append(s));
		
	}

	@Override
	public BinaryOperator<StringBuffer> combiner() {
		
		return ((sb1,sb2) -> (sb1.append(sb2)));
		
		
				
	}

	@Override
	public Function<StringBuffer, String> finisher() {
		
		return ((s) -> s.toString());
	}

	@Override
	public Set<Characteristics> characteristics() {
		
		return new HashSet<Collector.Characteristics>();
		
	}
	
}

public class Tmethods997 {

	public static void main(String[] args) {
		
            List<String> abb = List.of("Anand ","Arjun ","Jagtap");
           String s = abb.stream()
            .collect(new StringCollector());
           
           System.out.println(s);
	}

}
