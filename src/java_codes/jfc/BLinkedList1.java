package java_codes.jfc;

import java.util.ArrayList;
import java.util.LinkedList;

                         // time complexity for the getting element or object
class Student99
{
	int roll;
	String name;
	char gen;
	double fee;
	double ratings;
	
	Student99(int roll , String name, char gen, double fee ,double ratings)
	{
		this.roll=roll;
		this.name=name;
		this.gen=gen;
		this.fee= fee;
		this.ratings= ratings;
		
	}
}

public class BLinkedList1 {

	public static void main(String[] args) {
		
		Student99 xx = new Student99(1,"anand",'M',555.555,3.5);
		
		ArrayList<Student99> list1 = new ArrayList<Student99>();
		//LinkedList<Student99> list1 = new LinkedList<Student99>();
		
		for(int i=0; i<10000000;i++)
		{
			list1.add(xx);
		}
		
		long Start_time = System.nanoTime();
		System.out.println(list1.get(99000));
		
		long End_time = System.nanoTime();
		
		System.out.println("the total time for gating object is"+(End_time-Start_time));

	}

}
