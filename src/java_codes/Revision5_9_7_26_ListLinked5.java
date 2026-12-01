package java_codes;

import java.util.LinkedList;
import java.util.List;

class Student143
{
	int id;
	String name;
	String mono;
	String gender;
	
	public Student143(int id , String name,String mono , String gender)
	{
		this.id=id;
		this.name=name;
		this.mono=mono;
		this.gender=gender;
		
		System.out.println(name);
		System.out.println(id);
		System.out.println(mono);
		System.out.println(gender);
		System.out.println("+===============================================+");
	}
	
	public String toString()
	{
		return id+ " "+ name +" "+ mono +" "+gender;
		
	}
}

public class Revision5_9_7_26_ListLinked5 {

	public static void main(String[] args) {
		
		Student143 std = new Student143(11,"Shivraj","9822956522","Male");
		Student143 std1 = new Student143(11,"Shivraj","9822956522","Male");
		Student143 std2 = new Student143(11,"Shivraj","9822956522","Male");
		Student143 std3 = new Student143(11,"Shivraj","9822956522","Male");
		Student143 std4 = new Student143(11,"Shivraj","9822956522","Male");
		Student143 std5 = new Student143(11,"Shivraj","9822956522","Male");
		
		LinkedList<Student143> ll = new LinkedList<>();
		ll.add(std5);
		ll.add(std4);
		ll.add(std3);
		ll.add(std2);
		ll.add(std1);
		ll.add(std);
		
		System.out.println(ll.size());
		
		System.out.println(ll);

	}

}
