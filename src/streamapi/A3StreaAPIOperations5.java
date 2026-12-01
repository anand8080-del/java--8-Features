package streamapi;

import java.util.List;

class Student01
{
	int id;
	String name;
	double fees;
	
	public Student01(int id , String name , double fees)
	{
		this.id=id;
		this.name=name;
		this.fees=fees;
		
	}
	
	public boolean equals(Object obj)
	{
		Student01 std = (Student01) obj;
		
		return this.id==std.id && this.name.equals(std.name) && this.fees== std.fees;
	}
	
	public int hashCode()
	{
		return id;
	}
	
	public String toString()
	{
		return this.id + " "+ this.name+ " "+this.fees;
	}
}

public class A3StreaAPIOperations5 {

	public static void main(String[] args) {
		
		Student01 an = new Student01(1,"Anand",222.255);
		Student01 an1 = new Student01(1,"Anand",222.255);
		Student01 an2 = new Student01(1,"Anand",222.255);
		Student01 an3 = new Student01(2,"Anand",222.255);
		Student01 an4 = new Student01(1,"Anand",222.255);
		Student01 an5 = new Student01(3,"Anand",222.255);
		

		List<Student01> list1 = List.of(an,an1,an2,an3,an4,an5);
		
		list1.stream()
		.distinct()
		.forEach((i) -> {System.out.println(i);});

	}

}
