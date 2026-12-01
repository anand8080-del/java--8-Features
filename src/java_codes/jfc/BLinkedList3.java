package java_codes.jfc;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
                        // REVERSE THE LINKED LIST

public class BLinkedList3 {

	public static void main(String[] args) {
		
		LinkedList<Integer> list = new LinkedList<Integer>();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		
//		Iterator<Integer> forward = list.iterator();
//		while(forward.hasNext())
//		{
//			System.out.println( forward.next());
//		}
//		
//		System.out.println();
//		
//		// LIST.SIZE USED FOR THE MOVE CURSOR AT THE END 
//		
//		ListIterator<Integer> reverse = list.listIterator(list.size());
//		while(reverse.hasPrevious())
//		{
//			System.out.println(reverse.previous());
//		}
		
		// using the inhancefor loop
		
//		LinkedList<Integer> reverse = new LinkedList<>();
//		
//		
//		for(int i: list)
//		{
//			reverse.addFirst(i);
//		}
//		
//		System.out.println(reverse);
		
		Collections.reverse(list);
		System.out.println(list);

	}

}
