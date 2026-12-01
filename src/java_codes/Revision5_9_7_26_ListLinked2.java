package java_codes;  // calculate the time for getting the Elements //

import java.util.LinkedList;

class Student52
{
	int id;
	String name;
	char gender;
	double fee;
	double ratings;
	
	
	public Student52(int id, String name, char gender, double fee, double ratings)
	{
		this.id=id;
		this.name=name;
		this.gender=gender;
		this.fee=fee;
		this.ratings=ratings;
		
	}
}

public class Revision5_9_7_26_ListLinked2 {

	public static void main(String[] args) {
		
		//Student52 str = new Student52(1,"Anand",'M',20000.20,5);
		
		LinkedList<Student52> ll = new LinkedList<Student52>();
		
		for(int i=0;i<10000000;i++)
		{
			ll.add(new Student52(1,"Anand",'M',20000.20,5));
		}

		long start_time = System.nanoTime();
		
		System.out.println(ll.get(90000));
		
		long end_time = System.nanoTime();
		
		System.out.println(end_time - start_time);
		
		// you have to calculate any time coplexity same process for that
		
		//Required time for the Arraylist is 391500 and for the Linked List is 2935600
		
		//requored more time in Linked list
		
		
	}

}
