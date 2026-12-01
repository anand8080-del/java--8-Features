package java_codes;  //ArrayDeque //

// with the help of ArrayDeque We can perform both operations Queuq As well as Stack
// Inside the ArrayDeque both methods are present Stack And Queue
//its not Synchronized
// its not threadSafe
// its faster than the stack and LinkedList
//its a both ended Same As Queue data add in back direction and remove from the forward directiion
//its allow the duplicate elements
//its not allow the null elements its provide null pointer Exception
// its Also follow FIFO principle 

import java.util.ArrayDeque;
import java.util.Arrays;

public class Revision5_9_7_26_ListDeQueue1 {

	public static void main(String[] args) {
		
		ArrayDeque<Integer> ADQ = new ArrayDeque<Integer>(Arrays.asList(10,20,30,40,50,60,70,80,90));
		
		
		System.out.println(ADQ);
	
		System.out.println(ADQ.pollFirst());
		
		System.out.println(ADQ.pop());
		
		System.out.println(ADQ.offer(10));
		
		System.out.println(ADQ);
		
		
		
		

	}

}
