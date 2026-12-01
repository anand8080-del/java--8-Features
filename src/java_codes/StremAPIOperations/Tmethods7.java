package java_codes.StremAPIOperations;

import java.util.List;
import java.util.function.BinaryOperator;

public class Tmethods7 {

	public static void main(String[] args) {
		
		BinaryOperator<Integer> abb =
				(s1,s2) -> {return s1+s2;};
				
				System.out.println(abb.apply(10, 10));

				
				
				
				
				List<Integer> list = List.of(10,200,30,520,822,52554);
				
				BinaryOperator<Integer> ob1 = (s1,s2) -> {return s1+ s2;};
				
				int totall =list.stream()
				.reduce(0, ob1);
				
				System.out.println(totall);
				
	}

}
