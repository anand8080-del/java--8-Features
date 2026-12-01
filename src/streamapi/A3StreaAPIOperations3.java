package streamapi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class A3StreaAPIOperations3 {

	public static void main(String[] args) {
	
		List<Integer> list = List.of(10,50,30,40,900,60,70,80,90);
		
// in this list all elements matches the Condition i>10 then and then only all match returns true otherwise returns false
		// its internally works like a & all elements inside list true tehn only true otherwise false
		
		boolean result = list.stream().allMatch((i) -> {return i>10;});
		
		System.out.println(result);
		
		System.out.println("+=================================================+");
		
		List<Integer> list1 = List.of(10,50,30,40,900,60,70,80,90);
	boolean result1 = list1.stream().anyMatch((i) -> {return i>10;});

//in this method if any element inside the list matches the condition then Output is true if all not matches that time only fallse 
	// its internally works like a OR operator
	//if at least one element inside the list matches condition then truee otherwise false
	     System.out.println(result1);
	     
	     //sorted //
	     
	     System.out.println("===================================================");
	     
	     List<Integer> list3 = new ArrayList<>(Arrays.asList(10,20,30,40,50,80,10,50,60,80,901,2,22));
	     
	     list3.stream().sorted().forEach((i) -> {System.out.println(i);});
	     
	     System.out.println("=====================================================");
	     
	     List<Integer> list4 = new ArrayList<>(Arrays.asList(10,20,30,40,50,80,10,50,60,80,901,2,22));
	     
	     list4.stream()
	     .sorted((i,j) -> {return Integer.compare(j, i);})
	     .forEach((i) -> {System.out.println(i);});
	     
	     
	     System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
	     
	     
	     List<Integer> list5 = new ArrayList<>(Arrays.asList(10,20,30,40,50,80,10,50,60,80,901,2,22));

	     list5.stream()
	     .sorted((i,j) -> {return Integer.compare(j, i);})
	     .distinct()   // get only unique elements-----if you use Distinct with costaom class then you need to override .equals and .hashcode
	     .peek((i) -> {System.out.println("peek Element" + i);})
	     .forEach((i) -> {System.out.println(i);});
	     
	     
	     
	     
	     
		
		
		
	}

}
