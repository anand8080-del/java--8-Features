package java_codes;

import java.util.Collections;

import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class Revision5_9_7_26_ListLinked4 {

	public static void main(String[] args) {
		// reverse the linked list using ListIterator
		
		LinkedList<Integer> list1 = new LinkedList<>(List.of(10,20,3,0,20,3,040,50,60,70));
		
		ListIterator<Integer> itr = list1.listIterator();
		
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		
		System.out.println("==============REVERSE THE LINKEDLIST================");
		
		while(itr.hasPrevious())
		{
			System.out.println(itr.previous());
		}
		
		System.out.println("==================USING FOR LOOP================");
		// using for loop
		LinkedList<Integer> list2 = new LinkedList<>();
		for(int res:list1)
		{
			list2.addFirst(res);
		}
          System.out.println(list2);
          
          
          System.out.println("===============USING COLLECTION CLASS============");
          
          Collections.reverse(list1);
          System.out.println(list1);
	}

}
