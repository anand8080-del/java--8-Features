package java_codes.StremAPIOperations;

import java.util.List;

public class Abab {

	public static void main(String[] args) {
		List.of("Anand","samadhan","prasad")
		.stream()
		.map((i) -> {return new StringBuffer(i).reverse();})
		.forEach((i) -> {System.out.println(i);});
		
		
	}

}
