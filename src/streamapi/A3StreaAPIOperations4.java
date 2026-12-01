package streamapi;    //Sorting With Costom Class //

import java.util.List;

class Student00 {
	int id;
	String name;
	double salary;
	
	public Student00(int id, String name , double salary)
	{
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	
	public String toString()
	{
		return id+ " "+ name + " "+ salary;
	}
	
}

public class A3StreaAPIOperations4 {

	public static void main(String[] args) {
		
		Student00 anu = new Student00(1,"Anuradha",32000);
		Student00 anu1 = new Student00(5,"radha",32000);
		Student00 anu2 = new Student00(7,"Anuj",32000);
		Student00 anu3 = new Student00(2,"Anand",32000);
		Student00 anu4 = new Student00(4,"Arati",32000);
		Student00 anu5 = new Student00(3,"Arjun",32000);
		Student00 anu6 = new Student00(6,"rani",32000);
		
		
		List<Student00> list = List.of(anu,anu1,anu2,anu3,anu4,anu5,anu6);
		
		list.stream()
		.sorted((i,j) -> {return Integer.compare(j.id, i.id);})
		.peek((i) -> {System.out.println("peek elemet " + i);})
		.forEach((i) -> {System.out.println(i);});
		


	}

}

