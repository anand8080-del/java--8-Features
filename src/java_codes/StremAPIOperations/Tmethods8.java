package java_codes.StremAPIOperations;

import java.util.function.BinaryOperator;

public class Tmethods8 {

	public static void main(String[] args) {
		
		//1)apply method in Binary Operator
		BinaryOperator<Integer> ab = (s1,s2) -> (s1+s2);
		System.out.println(ab.apply(10, 200));
		
		//2)minBy method
		
		BinaryOperator<Integer> ab1 = BinaryOperator.minBy(Integer::compareTo);
		System.out.println(ab1.apply(10, 5));
		
	    BinaryOperator<Integer> ab3 = BinaryOperator.minBy((a,b)-> {return a.compareTo(b);});
	    System.out.println(ab3.apply(200, -200));
	    
	    //3)maxBy method
	    
	    BinaryOperator<Integer> ab4 = BinaryOperator.maxBy(Integer::compareTo);
	    System.out.println(ab4.apply(20, 50));
	    
	    BinaryOperator<Integer> ab5 = BinaryOperator.maxBy((a,b) -> {return a.compareTo(b);});
	    System.out.println(ab5.apply(20, -20));
		

	}

}
