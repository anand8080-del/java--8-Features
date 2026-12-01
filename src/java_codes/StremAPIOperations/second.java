package java_codes.StremAPIOperations;

import java.util.List;
import java.util.function.Predicate;

//class Anand implements Predicate<Integer>
//{
//	public boolean test(Integer i)
//	{
//		return i%2==0;
//	}
//}

public class second {

	public static void main(String[] args) {
		
		//Anand an = new Anand();
		List<Integer> list1 = List.of(1,2,3,4,5,6,7,8,9,10);
		//list1.stream().filter(an).forEach((i) -> {System.out.println(i);});
		
		list1.stream().filter((i) -> {return i%2==0;}).forEach((i) -> {System.out.println(i);});

	}

}
