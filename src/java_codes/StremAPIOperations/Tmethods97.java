package java_codes.StremAPIOperations;

import java.util.List;



public class Tmethods97 {

	public static void main(String[] args) {
		
		//Example of an arbitrary type
	  
		List<String> names = List.of("anand","java","python","Dotnet");
		
		names.stream()
		.map(String::length)   // String s -> s object bydefault create java at runtime in Arbitrary object
		.forEach(System.out::println);
		
		//Example of an perticular object
		// if you have to perform operation likes concat, append with the help of two diiferant Strings or StringBuffer that time used parameter for second string is perticular object
		List<String> names1 = List.of("Anand","maharashtra","Raigad","Rajgad");
		String s="hello: ";
		names1.stream()
		.map(s::concat)
		// s : is the peticular object at the place of arbitrary
		.forEach(System.out::println);
		
		
		
		//Example of an Perticular type
		List<String> list1 = List.of("anand ","jai hind" , " jay maharashtra");
		StringBuffer xx = new StringBuffer("Helooo: ");
		list1.stream()
		.map(xx::append)
		// xx is the perticular type
		.forEach(System.out::println);
		
		
		

	}

}
