package java_codes.StremAPIOperations;

import java.util.ArrayList;
import java.util.List;

class Student
{
	int roll;
	String name;
	
//	public Student(int roll,String name)
//	{
//		this.roll=roll;
//		this.name=name;
//	   	
//	}
	
}

public class Third {

	public static void main(String[] args) {
		
//		Student xx = new Student(10,"raja");
//
//		Student xy = new Student(11,"anand");
//		
//		Student xz = new Student (12,"Anuradha");
         Student xx = new Student();
         xx.roll=10;
         xx.name="anand";
         Student xy = new Student();
         xy.roll=11;
         xy.name="Anuradha";
         Student xz = new Student();
         xz.roll=13;
         xz.name="raja";
		
		List<Student> xxx = List.of(xx,xy,xz);
		
		xxx.stream().filter((i) -> {return i.name.length()>4;}).forEach((i) -> {System.out.println(i.roll+" "+i.name);});
		
				
		
		
		
	}

}
