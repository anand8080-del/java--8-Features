package java_codes;

import java.util.ArrayDeque;
import java.util.Deque;

public class Revision5_9_7_26_ListDeQueue {

	public static void main(String[] args) {
	
		Deque<Integer> DQ = new ArrayDeque<>();
		DQ.add(10);
		
		DQ.addFirst(20);
		                   // Throws Exception IllegalArgumentException , IllegalStateException And ClassCastException
		DQ.addLast(30);
		
		DQ.offerFirst(20);
		                   // Only Returns True Or follse methods Return type is Boolean
		DQ.offerLast(30);
		
		DQ.removeFirst();
		                   // Throws No SuchElementException
		DQ.removeLast();
		
		DQ.pollFirst();
		                   // only returns null
		DQ.pollLast();
		
		DQ.getFirst();
		                  // Throws Exception NoSuchElementException
		DQ.getLast();
		
		DQ.peekFirst();
		                  // returns null only not throws any Exception
		DQ.peekLast();
		
		DQ.removeFirstOccurrence(10);
		
		DQ.removeLastOccurrence(20);
		
		
		
		System.out.println(DQ);
	}

}
