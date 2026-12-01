package java_codes.StremAPIOperations;

import java.util.List;

class Student65
{
	int id;
	String name;
	double remaining_fee;
	
	public Student65(int id,String name,double remaining_fee)
	{
		this.id=id;
		this.name=name;
		this.remaining_fee=remaining_fee;
	}
}

public class TTR2 {

	public static void main(String[] args) {
		
		Student65 st = new Student65(10,"Anand",20000);
		
		Student65 st2 = new Student65(11,"radha",000);
		Student65 st3 = new Student65(10,"Tejas",50000);
		Student65 st4 = new Student65(10,"samadhan",2000);
		
		List<Student65> list = List.of(st,st2,st3,st4);
		
		list.stream()
		.filter((i) ->{return i.remaining_fee>00;})
		.forEach((j) -> {System.out.println(j.name);});

		
		

	}

}
