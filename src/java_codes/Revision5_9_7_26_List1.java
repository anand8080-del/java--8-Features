package java_codes;

import java.util.ArrayList;
import java.util.List;

public class Revision5_9_7_26_List1 {

	public static void main(String[] args) {
		// List Without Generics Stores multiple dataypes //
		
		List list1 = new ArrayList();
		list1.add("Anand");
		list1.add(10);
		list1.add(123.02);   //its not a type safe
		                     // Example Instagram comments
		list1.addLast(85);
		
		System.out.println(list1);
		

		
		// with generics
		
		List<String > list11 = new ArrayList<>();
		list11.add("Anand");
	//	list1.add(55);    // if you try to add Another datatype its gives a Compile time Errors
		list11.add("Anuradha");
		
		System.out.println(list11);
		
		//methods of list
		/**
		 * add()
		 * add(integer , elements)
		 * remove(index)
		 * remove(object)
		 * set()
		 * get()
		 * isEmpty()
		 * size()
		 * addAll()
		 * isClear()
		 * Etc...........
		 */
		
	}

}
