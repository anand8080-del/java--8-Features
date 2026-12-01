package java_codes.StremAPIOperations;

import java.util.function.BiFunction;
import java.util.function.BinaryOperator;

public class TTR9 {

	public static void main(String[] args) {
		
		BiFunction<String, String, Integer> B1 = ((i,j) -> {return i.length()+j.length();});
		System.out.println(B1.apply("Anand", "Anuradha"));
		
		System.out.println("**************************************************************");
		BinaryOperator<Integer> B2 = ((i,j) -> {return i+j;});
		System.out.println(B2.apply(1000, 200));
		
		System.out.println("***********************************************");
		
		//Inside the binary operator two methods minBY and maxBy both are static methods

	}

}
