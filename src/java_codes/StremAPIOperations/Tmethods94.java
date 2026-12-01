package java_codes.StremAPIOperations;

import java.util.List;

//noneMatch() in StremAPI

public class Tmethods94 {

	public static void main(String[] args) {
		
		List<Integer> list1 = List.of(10,11,20,30,40,50,60);
		boolean result =  list1.stream()
		.noneMatch((i) -> (i%2==0));
		
		System.out.println(result);
		
	}

}
