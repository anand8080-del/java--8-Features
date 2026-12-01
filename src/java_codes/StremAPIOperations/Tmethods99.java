package java_codes.StremAPIOperations;

import java.util.List;

public class Tmethods99 {

	public static void main(String[] args) {
		
		List<String> anand = List.of("Anand" , " Samadhan","tejas","yash");
		anand.stream()
		.map(StringBuffer::new)
		.map(StringBuffer::reverse)
		.map(StringBuffer::toString)
		.forEach(System.out::println);
		
		

	}

}
