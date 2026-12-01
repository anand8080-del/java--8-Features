package java_codes;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;

public class Revision5_9_7_26_ListLinkedHashSet {

	public static void main(String[] args) {
		 // its same as hashset only differsnce is slower than the hashset and maintain insertion order 
		// internal Structure hashmap and doubly linked List
		
		LinkedList<Integer> ll = new LinkedList<>();
		ll.add(10);
		ll.add(10);
		ll.add(20);
		ll.add(50);
		
		System.out.println(ll);
		
		System.out.println("=====================================================");
		
		LinkedHashSet<Integer> ll1 = new LinkedHashSet<>();
		ll1.addAll(ll);
		System.out.println(ll1);  // duplicates not allow and maintain insertion order

	}

}
