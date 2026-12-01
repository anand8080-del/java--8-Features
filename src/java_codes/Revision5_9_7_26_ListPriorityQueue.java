package java_codes;

import java.util.PriorityQueue;
import java.util.Queue;

public class Revision5_9_7_26_ListPriorityQueue {
	
	// its Store data based on the priority not on insertion order
	// its internally use binary heap
	// its not maintain insertion Order
	// its a soretd Resizable aray
	//complete binary tree property

	public static void main(String[] args) {
		
          Queue<Integer> Q = new PriorityQueue<>();
          Q.offer(10);
          Q.offer(20);
          Q.offer(3);
          Q.offer(4);
          
          // Always remove smallest element in this case 
          
          Q.poll();
          System.out.println(Q);
	}

}
