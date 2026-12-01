package java_codes.jfc;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Objects;

class Student77
{
	int id;
	String name ;
	String Dep_name;
	
	public Student77(int id,String name,String Dep_name)
	{
		this.id=id;
		this.name=name;
		this.Dep_name=Dep_name;
	}
	// used for the Printing Object
	public String toString()
	{
		return id+" "+ name + " " + Dep_name;
	}
	
	//used to check logical Equality
	
	public boolean equals(Object o)
	{
		if(this==o) return true;
		if(!(o instanceof Student77)) return false;
		
		Student77 s = (Student77) o;
		
		return id==s.id && name.equals(s.name) && Dep_name.equals(s.Dep_name);
		
	}
	
	public int hashCode()
	{
		return Objects.hash(id,name,Dep_name);
	}
	
}

public class BLinkedList6 {

	public static void main(String[] args) {
		
		Student77 xx = new Student77(1,"anand","electronics");
		Student77 xx1 = new Student77(2,"tejas","computer");

		Student77 xx2 = new Student77(1,"anand","maharashtrian");

		LinkedList<Student> list = new LinkedList<Student>();
		
		
		

	}

}
