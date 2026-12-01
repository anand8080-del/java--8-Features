package java_codes;

import java.util.LinkedList;
import java.util.List;

public class Revision5_9_7_26_ListLinked3 {

	public static void main(String[] args) {
		
		// REMOVE METHOD IN AN LINKED LIST 
		
		LinkedList<Integer> l1 = new LinkedList<>();
		l1.add(10);
		l1.add(20);
		l1.add(30);
		l1.add(40);
		l1.add(50);
		
		
		System.out.println(l1.remove(0));
		System.out.println(l1);
        System.out.println(l1.remove(30)); // its not remove object its remove index based 
                                           // its throws indexOutofBoundException
        //for the removing Objects 
        System.out.println(l1.remove(Integer.valueOf(20)));
        System.out.println(l1);
	}

}
