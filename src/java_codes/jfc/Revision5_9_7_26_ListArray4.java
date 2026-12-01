package java_codes.jfc;

import java.util.ArrayList;

class Student42
{
	String name;
	int id;
	String mob;
	
	public Student42(String name , int id , String mob)
	{
		this.name=name;
		this.id=id;
		this.mob=mob;
	}
	
	public void info()
	{
		System.out.println(name);
		System.out.println(id);
		System.out.println(mob);
	}
}

public class Revision5_9_7_26_ListArray4 {

	public static void main(String[] args) {
		
		ArrayList<Student42> list = new ArrayList<>();
		
		Student42 xx = new Student42("Anand",101,"7822958257");
		
		Student42 xx1 = new Student42("Ananddd",102,"9834838435");
		
		Student42 xx2 = new Student42("Anuuuradha", 103, "001484");
		
		list.add(xx);
		list.add(xx1);
		list.add(xx2);
		
		xx.info();
		System.out.println("==================================");
		xx1.info();
		System.out.println("==================================");
		xx2.info();
		

	}

}
