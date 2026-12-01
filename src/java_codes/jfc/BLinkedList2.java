package java_codes.jfc;

import java.util.ArrayList;
import java.util.LinkedList;

// time complexity for the remove method

class Employe88
{
	int id;
	String name;
	char gen;
	double salary;
	double ratings;
	
	Employe88(int id,String name,char gen,double salary,double ratings)

	{
		this.id=id;
		this.name= name;
		this.gen=gen;
		this.salary=salary;
		this.ratings=ratings;
		
	}
}

public class BLinkedList2 {

	public static void main(String[] args) {
		
		ArrayList<Employe88> list1 = new ArrayList<Employe88>();
		int j=1;
		for(int i=0;i<10000000;i++)
		{
			list1.add(new Employe88(j++,"anand",'M',5555.2111,3.4));
		}
		
		long Start_time = System.nanoTime();
		
		System.out.println(list1.removeLast());
		
		long End_time = System.nanoTime();
		
		System.out.println("the totall required time is: "+(End_time-Start_time));
		
		
		// for the removing middle element LINKEDLIST faster then the ARRAYLIST
		//for the removing first element arraylist required large time than the linkedlist
		// removing last element both required less time

	}

}
