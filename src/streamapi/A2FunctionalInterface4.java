package streamapi;

import java.util.List;
import java.util.function.Function;

class Student54
{
	int marks;
	
	public Student54(int marks)
	{
		this.marks=marks;
	}
	
}

public class A2FunctionalInterface4 {

	public static void main(String[] args) {
		
		Student54 ss = new Student54(100);
		
		Function<Integer,String> ss1 = (i) -> {
			
			if(ss.marks>50)
			{
		       return "FIRST CLASS";
			}
			
			return "NOT FIRST CLASS";
		};
		
		System.out.println(ss1.apply(100));
		
		
		

	}

}
