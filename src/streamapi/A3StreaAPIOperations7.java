package streamapi;

import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;

public class A3StreaAPIOperations7 {
	
	public static void main(String[] args) {
		
		BiFunction<String,String[],Integer> bi= (i,j) -> {return i.length()+j.length;};
		
		int result =bi.apply("Anand", new String[] {"Anand","arambh","hai","Prachand"});
		
		System.out.println(result);
		
		
		
		BinaryOperator<Integer> s1 = (i,j) -> {return i+j;};
		
		int result1 = s1.apply(10,20);
		
		System.out.println(result1);
		
		System.out.println("============================SEPERATOR================================");
		
		//find the total bill of Shopping
		
		List<Integer> list = List.of(10,20,30,40,50,60,70);
		
		BinaryOperator<Integer> bill = (s3,s2) -> {return s3+s2;};
		
		int Peyment =list.stream()
		.reduce(0,bill);
		
		
		System.out.println(Peyment);
		
		System.out.println("+===========================SEPERATOR===================================");
		
		BinaryOperator<Integer> b1 = BinaryOperator.minBy(Integer::compareTo);
		
		int result4 =b1.apply(10,20);
		
		System.out.println(result4);
		
		System.out.println("+===========================SEPERATOR===================================");
		
		
		BinaryOperator<Integer> b2 = BinaryOperator.maxBy((i,j) -> {return i.compareTo(j);});
		
		System.out.println(b2.apply(30, 1000));
	}
}
