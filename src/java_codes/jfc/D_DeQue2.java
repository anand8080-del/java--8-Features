package java_codes.jfc;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Iterator;

//Deque Interface in java 
public class D_DeQue2 {

	public static void main(String[] args) {
		
        ArrayDeque<Integer> dq = new ArrayDeque<Integer>();
        
        dq.offer(10);
        dq.offerFirst(5);
        dq.offerLast(20);
        
//        while(!dq.isEmpty())
//        {
//        	  System.out.println(dq.pollFirst());
//        }
        System.out.println(dq.pollFirst());
       // System.out.println(dq.removeFirst());
        
        System.out.println(dq.peekFirst());
        System.out.println(dq.peekLast());
        System.out.println(dq.getFirst());
        System.out.println(dq.getLast());
        
        System.out.println(dq.removeFirstOccurrence(10));
        System.out.println(dq);
        
        System.out.println(dq.removeLastOccurrence(5));
        System.out.println(dq);
        
        System.out.println(dq.removeLastOccurrence(20));
        System.out.println(dq);
        
        System.out.println(dq.removeLastOccurrence(null));
        System.out.println(dq);
        
        System.out.println("**************************************************");
        
        Deque<Integer> dq1 = new ArrayDeque<Integer>(Arrays.asList(10,20,30,40,50));
        
        Iterator<Integer> I1 = dq1.iterator();
        while(I1.hasNext())
        {
        	System.out.println(I1.next());
        }
        
        System.out.println("*****************************************************");
        
        Iterator<Integer> I2 = dq1.descendingIterator();
        while(I2.hasNext())
        {
        	System.out.println(I2.next());
        }
        
        System.out.println("******************************************************");
        
        System.out.println(dq1.reversed());
        
	}

}
