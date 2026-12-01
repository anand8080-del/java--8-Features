package streamapi;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

class Student09 implements Predicate<Integer>
{
	public boolean test(Integer i)
	{
		return i>35;
	}

}



public class A3StreaAPIOperations {

	public static void main(String[] args) {
		
		Student09 std = new Student09();
		
		List<Integer> list = List.of(10,20,30,40,50,60,70,80,90,100);
		
		list.stream().filter(std).forEach((i) -> {System.out.println("They all passed Students "+i);});

		
		// filter and For Each Example 
		
		List<Integer> list1 = List.of(10,20,30,40,50,60,70,80,90);
		
		list1.stream().filter((i) -> {return i%2==0;}).forEach((s) -> {System.out.println(s*19952478);});
		
		
	}

}
