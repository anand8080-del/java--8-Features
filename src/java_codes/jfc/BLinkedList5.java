package java_codes.jfc;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;

class Student7
{
	int id;
	String name;
	String Dep_name;
	
	public Student7(int id,String name,String Dep_name)
	{
		this.id=id;
		this.name=name;
		this.Dep_name=Dep_name;
		
	}
	
	
	
	
	public String toString()
	{
		return  id+" "+name + " "+Dep_name+ " ";
		
		
	}
}

public class BLinkedList5 {

	public static void main(String[] args) {
		
		Student7 xx= new Student7(1,"anand","electronics");
		Student7 xx1 = new Student7(1,"anand","electronics");
		Student7 xx2 = new Student7(2,"tejas","electrical");
		
		
		
		LinkedList<Student7> list = new LinkedList<>(Arrays.asList(xx,xx1,xx2));
		
		
		LinkedList<Student7> unique = new LinkedList<>(new LinkedHashSet<>(list));
		
		System.out.println(unique);
		

	}

}
