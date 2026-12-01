package java_codes.StremAPIOperations;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Student45
{
	int id;
	List<String> name;
	double fee;
	
	public Student45(int id,List<String> name,double fee)
	{
		this.id=id;
		this.name=name;
		this.fee=fee;
		
	}
	
	public String toString()
	{
		return this.id+ " "+this.name+ " "+this.fee;
		
	}
}



public class Tmethods996 {

	public static void main(String[] args) {
		
		List<Student45> abb = List.of(
				
				new Student45(101,List.of("Anand","samadhan"),5000),
				new Student45(102,List.of("tejas","Sammy"),2000)
				);
		
		abb.stream()
		.flatMap((i) -> (i.name.stream().map((j) -> ( j + "  Remeining fee is: "+i.fee))))
		.forEach(System.out::println);
		

	}

}
