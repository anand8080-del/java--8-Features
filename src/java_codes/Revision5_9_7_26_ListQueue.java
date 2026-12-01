package java_codes;

import java.util.LinkedList;
import java.util.Queue;

public class Revision5_9_7_26_ListQueue {

	public static void main(String[] args) {
		
		Queue<String> Q = new LinkedList<>();
		
		Q.add("Anand");     // its also throw IllegalStateException, IllegalArgumrntException , ClassCastException
		
		Q.offer("Anand");  
		
		
//		Q.remove();
//		Q.remove();
//		Q.remove();      THROW EXCEPTION NoSuchElementException
		
//		Q.poll();
//		Q.poll();
//		Q.poll();         NOT THROW EXCEPTION ONLY RETURN NULL
//		System.out.println(Q.poll());
		
		
		Q.poll();
		Q.poll();
		
//		System.out.println(Q.element());  //NoSuchElementException throws if Element not PRESENT
		
		System.out.println(Q.peek());     // NOT THROW EXCEPTION ONLY NULLL RETURN
		System.out.println(Q);

		
	
//		Q.poll();
//		
//		System.out.println(Q.element());
//		
//		System.out.println(Q.peek());

	}

}
